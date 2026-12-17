package com.example.todolist

import android.graphics.Bitmap
import android.graphics.Canvas
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.lifecycle.Lifecycle
import java.io.File
import org.junit.*
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.*
import org.robolectric.shadows.ShadowLog

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34], qualifiers = "w400dp-h840dp-port-xhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
class CampUiTest {
    @get:Rule val app = createAndroidComposeRule<MainActivity>()
    private fun text(label: String) = app.onNodeWithText(label)
    private fun shot(name: String) {
        app.waitForIdle()
        app.runOnIdle {
            val root = app.activity.window.decorView
            val frame = Bitmap.createBitmap(root.width, root.height, Bitmap.Config.ARGB_8888)
            root.draw(Canvas(frame))
            val folder = File("build/screens").also { it.mkdirs() }
            File(folder, "$name.png").outputStream().use {
                frame.compress(Bitmap.CompressFormat.PNG, 100, it)
            }
        }
    }

    @Test fun threeRowsFromAssets() {
        text("Скачать карту").assertIsDisplayed()
        text("Проверить фонарь").assertIsDisplayed()
        text("Упаковать провизию").assertIsDisplayed()
        text("Готово: 1 из 3").assertIsDisplayed()
        shot("start")
    }

    @Test fun tickAndProgress() {
        val tick = app.onNodeWithTag("tick-24")
        tick.assertIsOff().performClick().assertIsOn()
        text("Готово: 2 из 3").assertIsDisplayed()
        shot("progress")
        tick.performClick().assertIsOff()
    }

    @Test fun openAndReturn() {
        text("Проверить фонарь").performClick()
        text("Нужно сделать").assertIsDisplayed()
        shot("detail")
        text("Отметить готовым").performClick()
        text("Готово").assertIsDisplayed()
        text("Назад").performClick()
        app.onNodeWithTag("tick-24").assertIsOn()
    }

    @Test fun bottleState() {
        repeat(3) { text("+ 1").performClick() }
        text("Бутылок: 3").assertIsDisplayed()
        app.activityRule.scenario.recreate()
        text("Вода • 1500 мл").assertIsDisplayed()
        shot("water")
        text("Сбросить").performClick()
        text("Бутылок: 0").assertIsDisplayed()
    }

    @Test fun equipmentScroll() {
        text("Справочник снаряжения").performClick()
        text("Рюкзак").assertIsDisplayed()
        shot("gear")
        app.onNodeWithTag("guide").performScrollToIndex(9)
        text("Палатка").assertIsDisplayed()
        shot("last")
        app.activityRule.scenario.onActivity { it.onBackPressedDispatcher.onBackPressed() }
        text("Перед выходом").assertIsDisplayed()
    }

    @Test @Config(qualifiers = "w700dp-h900dp-port-xhdpi")
    fun medium() {
        app.onNodeWithTag("task-38").performClick()
        app.onNodeWithTag("right").assertIsDisplayed()
        text("Разложить перекусы по пакетам и убрать их в боковой карман рюкзака.").assertIsDisplayed()
        shot("medium")
    }

    @Test @Config(qualifiers = "w1000dp-h660dp-land-xhdpi")
    fun expanded() {
        app.onNodeWithTag("task-24").performClick()
        text("Отметить готовым").performClick()
        app.onNodeWithTag("tick-24").assertIsOn()
        shot("wide")
    }

    @Test fun lifeEvents() {
        val screen = app.activityRule.scenario
        screen.moveToState(Lifecycle.State.CREATED)
        screen.moveToState(Lifecycle.State.RESUMED)
        screen.recreate()
        val events = ShadowLog.getLogsForTag(MainActivity.TAG).map { it.msg }
        File("build/events.txt").writeText(events.joinToString("\n"))
        Assert.assertTrue(events.containsAll(listOf("onCreate", "onStart", "onResume",
            "onPause", "onStop", "onDestroy")))
    }
}
