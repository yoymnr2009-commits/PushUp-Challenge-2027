package com.yochanan.pushup

import android.content.Context
import java.time.LocalDate

class Store(context: Context) {
    private val prefs = context.getSharedPreferences("challenge", Context.MODE_PRIVATE)
    fun count(date: LocalDate): Int = prefs.getInt("count_$date", 0).coerceAtLeast(0)
    fun setCount(date: LocalDate, value: Int) { prefs.edit().putInt("count_$date", value.coerceAtLeast(0)).apply() }
    fun add(date: LocalDate, delta: Int): Int {
        val next = (count(date) + delta).coerceAtLeast(0)
        setCount(date, next)
        return next
    }
    fun note(date: LocalDate): String = prefs.getString("note_$date", "").orEmpty()
    fun setNote(date: LocalDate, value: String) { prefs.edit().putString("note_$date", value).apply() }
    var name: String
        get() = prefs.getString("name", "יוחנן") ?: "יוחנן"
        set(value) { prefs.edit().putString("name", value).apply() }
    var frontCamera: Boolean
        get() = prefs.getBoolean("front_camera", true)
        set(value) { prefs.edit().putBoolean("front_camera", value).apply() }
    var skeleton: Boolean
        get() = prefs.getBoolean("skeleton", true)
        set(value) { prefs.edit().putBoolean("skeleton", value).apply() }
    var vibrate: Boolean
        get() = prefs.getBoolean("vibrate", true)
        set(value) { prefs.edit().putBoolean("vibrate", value).apply() }
    var downAngle: Float
        get() = prefs.getFloat("down_angle", 90f)
        set(value) { prefs.edit().putFloat("down_angle", value.coerceIn(45f, 120f)).apply() }
    var upAngle: Float
        get() = prefs.getFloat("up_angle", 160f)
        set(value) { prefs.edit().putFloat("up_angle", value.coerceIn(130f, 180f)).apply() }
    var bodyAngle: Float
        get() = prefs.getFloat("body_angle", 150f)
        set(value) { prefs.edit().putFloat("body_angle", value.coerceIn(110f, 180f)).apply() }
}
