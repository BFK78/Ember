package com.example.ember.presentation.results

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun ResultsRoute(
    viewModel: ResultsViewModel,
    onRestart: () -> Unit,
    modifier: Modifier = Modifier,
) {
    ResultsScreen(
        state = viewModel.state,
        onRestart = onRestart,
        modifier = modifier,
    )
}
