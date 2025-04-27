package io.github.airdaydreamers.android.unity.embedded

import android.util.Log
import com.unity3d.player.UnityPlayer
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

object CommunicationManager {
    private const val TAG = "CommunicationManager"
    private const val OBJECT_NAME = "AndroidBridge"

    private val _dataStateFlow = MutableStateFlow("")
    val dataStateFlow:StateFlow<String> = _dataStateFlow

    @JvmStatic
    fun commandFromUnity(value: java.lang.String) {
        Log.i(TAG, "commandFromUnity: $value")
        _dataStateFlow.tryEmit(value.toString())
    }

    @JvmStatic
    fun sendCommandToUnity(value: String) {
        Log.i(TAG, "sendCommandToUnity: $value")
        UnityPlayer.UnitySendMessage(OBJECT_NAME, "ReceiveMessage", value)
    }
}