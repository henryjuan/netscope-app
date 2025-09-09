package com.example.netscope.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.netscope.ui.viewmodels.CellularViewModel

@Composable
fun CellularScreen(cellularViewModel: CellularViewModel = viewModel()) {
    val cellularInfo by cellularViewModel.cellularInfo.collectAsState()

    LazyColumn(modifier = Modifier.padding(16.dp)) {
        items(cellularInfo.toList()) { (key, value) ->
            Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
                Text("$key: $value")
            }
        }
    }
}