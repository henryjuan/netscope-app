package com.example.netscope

import androidx.annotation.DrawableRes

sealed class Screen(val route: String, @DrawableRes val icon: Int) {
    object Wifi : Screen("WiFi", R.drawable.ic_wifi)
    object Lan : Screen("LAN", R.drawable.ic_lan)
    object Bluetooth : Screen("Bluetooth", R.drawable.ic_bluetooth)
    object Nfc : Screen("NFC", R.drawable.ic_nfc)
    object Ir : Screen("IR", R.drawable.ic_ir)
    object Cellular : Screen("Cellular", R.drawable.ic_cellular)
    object Gps : Screen("GPS", R.drawable.ic_gps)
    object PortScanner : Screen("Port Scan", R.drawable.ic_port_scanner)
}
