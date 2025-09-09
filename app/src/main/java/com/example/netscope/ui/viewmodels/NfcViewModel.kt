package com.example.netscope.ui.viewmodels

import android.app.Application
import android.nfc.NfcAdapter
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class NfcViewModel(application: Application) : AndroidViewModel(application) {

    private val nfcAdapter: NfcAdapter? = NfcAdapter.getDefaultAdapter(application)

    private val _nfcStatus = MutableStateFlow("")
    val nfcStatus = _nfcStatus.asStateFlow()

    private val _tagInfo = MutableStateFlow("")
    val tagInfo = _tagInfo.asStateFlow()

    init {
        checkNfcStatus()
    }

    private fun checkNfcStatus() {
        if (nfcAdapter == null) {
            _nfcStatus.value = "NFC is not available on this device."
        } else if (!nfcAdapter.isEnabled) {
            _nfcStatus.value = "NFC is disabled. Please enable it in settings."
        } else {
            _nfcStatus.value = "NFC is enabled and ready to scan."
        }
    }

    fun onTagScanned(tag: android.nfc.Tag?) {
        if (tag != null) {
            val tagId = tag.id.joinToString(":") { "%02X".format(it) }
            _tagInfo.value = "Tag ID: $tagId"
        } else {
            _tagInfo.value = ""
        }
    }
}
