package com.nutomic.syncthingandroid.device

import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.nutomic.syncthingandroid.SyncthingApp
import com.nutomic.syncthingandroid.activities.SyncthingActivity
import com.nutomic.syncthingandroid.service.Constants
import com.nutomic.syncthingandroid.theme.ApplicationTheme
import jakarta.inject.Inject
import me.zhanghai.compose.preference.ProvidePreferenceTheme

class DeviceActivity : SyncthingActivity() {

    companion object {
        const val EXTRA_IS_CREATE = ".device.DeviceActivity.IS_CREATE"
        const val EXTRA_DEVICE_ID = ".device.DeviceActivity.DEVICE_ID"
        const val EXTRA_DEVICE_NAME = ".device.DeviceActivity.DEVICE_NAME"
        const val EXTRA_NOTIFICATION_ID = ".device.DeviceActivity.NOTIFICATION_ID"
    }

    @Inject
    lateinit var sharedPreferences: SharedPreferences

    private val viewModel: DeviceViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        (application as SyncthingApp).component().inject(this)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val expertMode = sharedPreferences.getBoolean(Constants.PREF_EXPERT_MODE, false)

        setContent {
            ApplicationTheme {
                ProvidePreferenceTheme {
                    DeviceScreen(
                        isCreate = viewModel.isCreate,
                        showExpertOptions = expertMode,
                        formState = viewModel.formData,
                        onFormStateChange = { viewModel.formData = it },
                        onBack = ::finish,
                    )
                }
            }
        }
    }

}