package com.example.netscope.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.netscope.ui.viewmodels.NfcViewModel

@Composable
fun NfcScreen(nfcViewModel: NfcViewModel = viewModel()) {
    val nfcStatus by nfcViewModel.nfcStatus.collectAsState()
    val tagInfo by nfcViewModel.tagInfo.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = nfcStatus)
        if (tagInfo.isNotEmpty()) {
            Text(text = tagInfo, modifier = Modifier.padding(top = 16.dp))
        }
    }
}