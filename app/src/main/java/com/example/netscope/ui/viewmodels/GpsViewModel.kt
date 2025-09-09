package com.example.netscope.ui.viewmodels

import android.Manifest
import android.app.Application
import android.content.Context
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Bundle
import androidx.core.content.ContextCompat
import androidx.lifecycle.AndroidViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class GpsViewModel(application: Application) : AndroidViewModel(application), LocationListener {

    private val locationManager = application.getSystemService(Context.LOCATION_SERVICE) as LocationManager

    private val _locationInfo = MutableStateFlow<Map<String, String>>(emptyMap())
    val locationInfo = _locationInfo.asStateFlow()

    private val _isListening = MutableStateFlow(false)
    val isListening = _isListening.asStateFlow()

    fun startListening() {
        if (ContextCompat.checkSelfPermission(getApplication(), Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER, 5000, 5f, this)
            _isListening.value = true
        }
    }

    fun stopListening() {
        locationManager.removeUpdates(this)
        _isListening.value = false
    }

    override fun onLocationChanged(location: Location) {
        val info = mutableMapOf<String, String>()
        info["Latitude"] = location.latitude.toString()
        info["Longitude"] = location.longitude.toString()
        info["Altitude"] = location.altitude.toString()
        info["Accuracy"] = location.accuracy.toString()
        info["Satellites"] = location.extras?.getInt("satellites", 0).toString()
        _locationInfo.value = info
    }

    override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}

    override fun onProviderEnabled(provider: String) {}

    override fun onProviderDisabled(provider: String) {}

    override fun onCleared() {
        super.onCleared()
        stopListening()
    }
}
