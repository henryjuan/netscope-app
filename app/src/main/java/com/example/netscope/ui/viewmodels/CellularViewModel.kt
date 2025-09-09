package com.example.netscope.ui.viewmodels

import android.Manifest
import android.app.Application
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import android.telephony.TelephonyManager
import androidx.core.content.ContextCompat
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class CellularViewModel(application: Application) : AndroidViewModel(application) {

    private val _cellularInfo = MutableStateFlow<Map<String, String>>(emptyMap())
    val cellularInfo = _cellularInfo.asStateFlow()

    init {
        getCellularInfo()
    }

    private fun getCellularInfo() {
        val telephonyManager = getApplication<Application>().getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager
        val info = mutableMapOf<String, String>()

        if (ContextCompat.checkSelfPermission(getApplication(), Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            info["Network Operator"] = telephonyManager.networkOperatorName
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                info["Network Type"] = when (telephonyManager.dataNetworkType) {
                    TelephonyManager.NETWORK_TYPE_GPRS -> "GPRS"
                    TelephonyManager.NETWORK_TYPE_EDGE -> "EDGE"
                    TelephonyManager.NETWORK_TYPE_UMTS -> "UMTS"
                    TelephonyManager.NETWORK_TYPE_HSDPA -> "HSDPA"
                    TelephonyManager.NETWORK_TYPE_HSUPA -> "HSUPA"
                    TelephonyManager.NETWORK_TYPE_HSPA -> "HSPA"
                    TelephonyManager.NETWORK_TYPE_CDMA -> "CDMA"
                    TelephonyManager.NETWORK_TYPE_EVDO_0 -> "EVDO rev. 0"
                    TelephonyManager.NETWORK_TYPE_EVDO_A -> "EVDO rev. A"
                    TelephonyManager.NETWORK_TYPE_1xRTT -> "1xRTT"
                    TelephonyManager.NETWORK_TYPE_LTE -> "LTE"
                    TelephonyManager.NETWORK_TYPE_HSPAP -> "HSPA+"
                    TelephonyManager.NETWORK_TYPE_NR -> "5G"
                    else -> "Unknown"
                }
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                telephonyManager.signalStrength?.let {
                    info["Signal Strength"] = it.cellSignalStrengths.joinToString(", ") { it.dbm.toString() + " dBm" }
                }
            }
        } else {
            info["Permission"] = "ACCESS_FINE_LOCATION permission not granted."
        }

        _cellularInfo.value = info
    }
}
