package com.nutomic.syncthingandroid.device

import androidx.annotation.StringRes
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import com.nutomic.syncthingandroid.R

internal class DeviceViewModel(savedStateHandle: SavedStateHandle) : ViewModel() {
    val isCreate: Boolean = savedStateHandle[DeviceActivity.EXTRA_IS_CREATE] ?: true
    var formData by mutableStateOf(DeviceFormState(
        id = savedStateHandle[DeviceActivity.EXTRA_DEVICE_ID] ?: "",
        name = savedStateHandle[DeviceActivity.EXTRA_DEVICE_NAME] ?: "",
    ))
}

internal data class DeviceFormState(
    val id: String = "",
    val name: String = "",
    val group: String = "",
    val addresses: String = "dynamic",
    val compression: Compression = Compression.METADATA,
    val introducer: Boolean = false,
    val autoAccept: Boolean = false,
    val pause: Boolean = false,
    val untrusted: Boolean = false,
)

internal enum class Compression(val value: String, @StringRes val label: Int) {
    NEVER("never", R.string.compress_never),
    METADATA("metadata", R.string.compress_metadata),
    ALWAYS("always", R.string.compress_always),
}