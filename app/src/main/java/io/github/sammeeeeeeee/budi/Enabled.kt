package io.github.sammeeeeeeee.budi

import android.content.Context

/** Budi's on/off switch. Off, Budi neither follows the buds nor shows its icon. */
object Enabled {
    private const val KEY = "enabled"

    fun get(context: Context) = prefs(context).getBoolean(KEY, true)

    fun set(context: Context, on: Boolean) = prefs(context).edit().putBoolean(KEY, on).apply()

    private fun prefs(context: Context) = context.getSharedPreferences("budi", Context.MODE_PRIVATE)
}
