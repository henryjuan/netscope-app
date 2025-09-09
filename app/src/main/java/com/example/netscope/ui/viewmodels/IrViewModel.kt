package com.example.netscope.ui.viewmodels

import android.app.Application
import android.content.Context
import android.hardware.ConsumerIrManager
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class IrViewModel(application: Application) : AndroidViewModel(application) {

    private val _irStatus = MutableStateFlow("")
    val irStatus = _irStatus.asStateFlow()

    init {
        checkIrStatus()
    }

    private fun checkIrStatus() {
        val irManager = getApplication<Application>().getSystemService(Context.CONSUMER_IR_SERVICE) as ConsumerIrManager
        if (irManager.hasIrEmitter()) {
            _irStatus.value = "IR Blaster is available on this device."
        } else {
            _irStatus.value = "No IR Blaster found on this device."
        }
    }
}
