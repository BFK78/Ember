package com.example.ember.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.ember.presentation.question.QuestionEffect
import com.example.ember.presentation.question.QuestionRoute
import com.example.ember.presentation.question.QuestionViewModel
import com.example.ember.presentation.results.ResultsRoute
import com.example.ember.presentation.results.ResultsViewModel

object EmberRoutes {
    const val QUESTION = "question"
    const val RESULTS = "results/{correct}/{total}/{skipped}/{longestStreak}"

    fun results(correct: Int, total: Int, skipped: Int, longestStreak: Int) =
        "results/$correct/$total/$skipped/$longestStreak"
}

@Composable
fun EmberNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
) {
    NavHost(
        navController = navController,
        startDestination = EmberRoutes.QUESTION,
        modifier = modifier,
    ) {
        composable(EmberRoutes.QUESTION) {
            val viewModel: QuestionViewModel = hiltViewModel()
            LaunchedEffect(viewModel) {
                viewModel.effects.collect { effect ->
                    when (effect) {
                        is QuestionEffect.NavigateToResults -> navController.navigate(
                            EmberRoutes.results(
                                correct = effect.correct,
                                total = effect.total,
                                skipped = effect.skipped,
                                longestStreak = effect.longestStreak,
                            )
                        ) {
                            popUpTo(EmberRoutes.QUESTION) { inclusive = true }
                        }
                    }
                }
            }
            QuestionRoute(viewModel)
        }

        composable(
            route = EmberRoutes.RESULTS,
            arguments = listOf(
                navArgument(ResultsViewModel.ARG_CORRECT) { type = NavType.IntType },
                navArgument(ResultsViewModel.ARG_TOTAL) { type = NavType.IntType },
                navArgument(ResultsViewModel.ARG_SKIPPED) { type = NavType.IntType },
                navArgument(ResultsViewModel.ARG_LONGEST_STREAK) { type = NavType.IntType },
            ),
        ) {
            val viewModel: ResultsViewModel = hiltViewModel()
            ResultsRoute(
                viewModel = viewModel,
                onRestart = {
                    navController.navigate(EmberRoutes.QUESTION) {
                        popUpTo(EmberRoutes.RESULTS) { inclusive = true }
                    }
                },
            )
        }
    }
}
