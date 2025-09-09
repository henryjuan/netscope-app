package com.example.netscope

import android.Manifest
import android.content.Intent
import android.nfc.NfcAdapter
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.netscope.ui.screens.*
import com.example.netscope.ui.theme.NetScopeTheme
import com.example.netscope.ui.viewmodels.NfcViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState

class MainActivity : ComponentActivity() {

    private val nfcViewModel: NfcViewModel by viewModels()

    @OptIn(ExperimentalPermissionsApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            NetScopeTheme {
                val permissionsState = rememberMultiplePermissionsState(
                    permissions = listOf(
                        Manifest.permission.ACCESS_FINE_LOCATION,
                        Manifest.permission.BLUETOOTH_SCAN,
                        Manifest.permission.BLUETOOTH_CONNECT
                    )
                )

                if (permissionsState.allPermissionsGranted) {
                    NetScopeApp() // Pass the viewModelStoreOwner
                } else {
                    PermissionsScreen(permissionsState)
                }
            }
        }
    }

    override fun onNewIntent(intent: Intent?) {
        super.onNewIntent(intent)
        if (NfcAdapter.ACTION_TAG_DISCOVERED == intent?.action) {
            val tag = intent.getParcelableExtra<android.nfc.Tag>(NfcAdapter.EXTRA_TAG)
            nfcViewModel.onTagScanned(tag)
        }
    }
}

@Composable
fun NetScopeApp() {
    val navController = rememberNavController()
    val items = listOf(
        Screen.Wifi,
        Screen.Lan,
        Screen.Bluetooth,
        Screen.Nfc,
        Screen.Ir,
        Screen.Cellular,
        Screen.Gps,
        Screen.PortScanner
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination
                items.forEach { screen ->
                    NavigationBarItem(
                        icon = { Icon(painterResource(id = screen.icon), contentDescription = null) },
                        label = { Text(screen.route) },
                        selected = currentDestination?.hierarchy?.any { it.route == screen.route } == true,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController, startDestination = Screen.Wifi.route, Modifier.padding(innerPadding)) {
            composable(Screen.Wifi.route) { WifiScreen() }
            composable(Screen.Lan.route) { LanScreen() }
            composable(Screen.Bluetooth.route) { BluetoothScreen() }
            composable(Screen.Nfc.route) { NfcScreen() }
            composable(Screen.Ir.route) { IrScreen() }
            composable(Screen.Cellular.route) { CellularScreen() }
            composable(Screen.Gps.route) { GpsScreen() }
            composable(Screen.PortScanner.route) { PortScannerScreen() }
        }
    }
}
