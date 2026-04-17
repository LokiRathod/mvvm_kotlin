package com.kotfow.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kotfow.utils.UiState
import com.kotfow.viewmodel.LoginViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(
    viewModel: LoginViewModel,
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var identifier by rememberSaveable { mutableStateOf("") }

    val canSubmit = remember(identifier) { identifier.isNotBlank() }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Login") }) },
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(PaddingValues(16.dp)),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text("Enter mobile number or email to receive OTP.")

            OutlinedTextField(
                modifier = Modifier.fillMaxWidth(),
                value = identifier,
                onValueChange = {
                    identifier = it
                    viewModel.resetError()
                },
                label = { Text("Mobile / Email") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Done),
            )

            when (uiState) {
                UiState.Loading -> {
                    RowLoading()
                }

                is UiState.Error -> {
                    val error = uiState as UiState.Error
                    Text(error.message)
                    if (error.canRetry) {
                        Button(
                            onClick = { viewModel.submit(identifier) },
                            enabled = canSubmit,
                        ) {
                            Text("Retry")
                        }
                    }
                }

                else -> Unit
            }

            Button(
                onClick = { viewModel.submit(identifier) },
                enabled = canSubmit && uiState !is UiState.Loading,
            ) {
                Text("Send OTP")
            }
        }
    }
}

@Composable
private fun RowLoading() {
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        CircularProgressIndicator()
        Spacer(Modifier.height(8.dp))
        Text("Sending OTP…")
    }
}
