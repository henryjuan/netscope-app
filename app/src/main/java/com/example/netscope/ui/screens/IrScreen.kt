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
import com.example.netscope.ui.viewmodels.IrViewModel

@Composable
fun IrScreen(irViewModel: IrViewModel = viewModel()) {
    val irStatus by irViewModel.irStatus.collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = irStatus)
    }
}