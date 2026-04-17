package com.kotfow.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil.compose.AsyncImage
import com.kotfow.domain.model.Profile
import com.kotfow.utils.UiState
import com.kotfow.viewmodel.ProfileNavEvent
import com.kotfow.viewmodel.ProfileViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    onBack: () -> Unit,
    onLogout: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isLoggingOut by viewModel.isLoggingOut.collectAsStateWithLifecycle()

    LaunchedEffect(viewModel) {
        viewModel.navEvents.collect { event ->
            when (event) {
                ProfileNavEvent.ToLogin -> onLogout()
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Profile") },
                navigationIcon = { IconButton(onClick = onBack) { Text("Back") } },
            )
        },
    ) { padding ->
        when (uiState) {
            UiState.Loading -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    CircularProgressIndicator()
                    Spacer(Modifier.height(8.dp))
                    Text("Loading profile…")
                }
            }

            is UiState.Error -> {
                val error = uiState as UiState.Error
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(PaddingValues(16.dp)),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Text(error.message)
                    Button(
                        modifier = Modifier.fillMaxWidth(),
                        onClick = viewModel::logout,
                        enabled = !isLoggingOut,
                    ) {
                        Text(if (isLoggingOut) "Logging out…" else "Logout")
                    }
                    Button(onClick = onBack) { Text("Back") }
                }
            }

            is UiState.Success -> {
                val profile = (uiState as UiState.Success<Profile>).data
                ProfileContent(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(PaddingValues(16.dp)),
                    profile = profile,
                    isLoggingOut = isLoggingOut,
                    onLogoutClick = viewModel::logout,
                )
            }

            else -> Unit
        }
    }
}

@Composable
private fun ProfileContent(
    modifier: Modifier,
    profile: Profile,
    isLoggingOut: Boolean,
    onLogoutClick: () -> Unit,
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        AsyncImage(
            modifier = Modifier
                .size(96.dp)
                .clip(MaterialTheme.shapes.medium),
            model = profile.avatarUrl,
            contentDescription = "Profile avatar",
        )
        Text(profile.name, style = MaterialTheme.typography.titleLarge)
        Text(profile.email, style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(12.dp))
        Text("Loaded from DataStore cache.")
        Spacer(Modifier.height(12.dp))
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = onLogoutClick,
            enabled = !isLoggingOut,
        ) {
            Text(if (isLoggingOut) "Logging out…" else "Logout")
        }
    }
}
