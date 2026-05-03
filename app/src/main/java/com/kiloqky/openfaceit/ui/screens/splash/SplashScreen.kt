package com.kiloqky.openfaceit.ui.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.NavController
import com.kiloqky.openfaceit.Login
import com.kiloqky.openfaceit.Main
import com.kiloqky.openfaceit.Splash
import com.kiloqky.openfaceit.ui.theme.OpenFaceitTheme
import kotlinx.coroutines.flow.collectLatest

@Composable
fun SplashScreen(navController: NavController) {
    val viewModel = hiltViewModel<SplashViewModel>()
    val lifecycle = LocalLifecycleOwner.current.lifecycle

    val state by viewModel.state.collectAsStateWithLifecycle()

    SplashContent(state)

    LaunchedEffect(viewModel) {
        lifecycle.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.effect.collectLatest {
                when (it) {
                    SplashUiEffect.NavigateToLogin -> navController.navigate(Login) {
                        popUpTo(Splash) {
                            inclusive = true
                        }
                    }

                    SplashUiEffect.NavigateToMain -> navController.navigate(Main) {
                        popUpTo(Splash) {
                            inclusive = true
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SplashContent(state: SplashUiState) {
    when (state) {
        SplashUiState.Error -> SplashError()
        SplashUiState.Loading -> SplashLoading()
    }
}

@Composable
private fun SplashLoading() {
    // TODO: Make a better state with text and beauty animation on screen's max size
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LinearProgressIndicator(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp)
                .align(Alignment.BottomStart)
        )
    }
}

@Composable
private fun SplashError() {
    // TODO: Make a error state
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        LinearProgressIndicator(
            modifier = Modifier
                .fillMaxWidth()
                .height(24.dp)
                .align(Alignment.BottomStart)
        )
    }
}

@Preview
@Composable
private fun SplashContentPreview(@PreviewParameter(SplashStateProvider::class) state: SplashUiState) {
    OpenFaceitTheme {
        SplashContent(state)
    }
}

private class SplashStateProvider : PreviewParameterProvider<SplashUiState> {
    override val values: Sequence<SplashUiState>
        get() = sequenceOf(SplashUiState.Loading, SplashUiState.Error)
}