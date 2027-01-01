package com.rp6utility.tile

import android.provider.Settings
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.util.Log

class GamepadLayoutTile : TileService() {

    companion object {
        private const val TAG = "GamepadLayoutTile"
        private const val GAMEPAD_LAYOUT_KEY = "game_controller_layout"
        private const val VALUE_NINTENDO = "nintendo"
        private const val VALUE_XBOX = "xbox"
    }

    override fun onStartListening() {
        super.onStartListening()
        updateTile(getLayout())
    }

    override fun onClick() {
        super.onClick()
        val current = getLayout()
        val next = if (current == VALUE_XBOX) VALUE_NINTENDO else VALUE_XBOX
        setLayout(next)
        updateTile(next)
        Log.d(TAG, "Toggled layout: $next")
    }

    private fun getLayout(): String {
        return try {
            val value = Settings.Secure.getString(contentResolver, GAMEPAD_LAYOUT_KEY)
            if (value.isNullOrBlank()) VALUE_NINTENDO else value
        } catch (e: Exception) {
            Log.e(TAG, "Error reading layout", e)
            VALUE_NINTENDO
        }
    }

    private fun setLayout(value: String) {
        try {
            Settings.Secure.putString(contentResolver, GAMEPAD_LAYOUT_KEY, value)
        } catch (e: Exception) {
            Log.e(TAG, "Error writing layout", e)
        }
    }

    private fun updateTile(layout: String?) {
        qsTile ?: return
        val isXbox = (layout == VALUE_XBOX)
        qsTile.apply {
            label = "RP6 Utility"
            subtitle = if (isXbox) "Xbox" else "Nintendo"
            state = if (isXbox) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
            updateTile()
        }
    }
}
