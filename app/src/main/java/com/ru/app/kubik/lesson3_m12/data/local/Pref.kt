package com.ru.app.kubik.lesson3_m12.data.local

import android.content.Context
import android.content.Context.MODE_PRIVATE
import androidx.core.content.edit

class Pref(context: Context) {

    private val pref = context.getSharedPreferences("Key", MODE_PRIVATE)

    fun setValue(value: Int) {
        pref.edit { putInt("key", value) }
    }

    fun getValue(): Int? {
        return pref.getInt("key", 0);
    }

    fun getBoard(): Boolean{
        return pref.getBoolean("board", false);
    }

    fun saveBoard(value: Boolean){
        pref.edit { putBoolean("board", value) };
    }

}