package com.ru.app.kubik.lesson3_m12.data.local

import android.content.Context
import android.content.Context.MODE_PRIVATE

class Pref(context: Context) {

    private val pref = context.getSharedPreferences("Key", MODE_PRIVATE)

    fun saveValue(text: String) {
        pref.edit().putString("key_value", text).apply()
    }

    fun getValue(): String? {
        return pref.getString("key_value", "first_value")
    }

    fun saveBoard(value: Boolean) {
        pref.edit().putBoolean("on_board", value).apply()
    }

    fun getBoard(): Boolean {
        return pref.getBoolean("on_board", false)
    }

}