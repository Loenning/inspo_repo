package com.example.studentnumber.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.studentnumber.viewmodel.GameViewModel
import androidx.navigation.NavController
import androidx.compose.ui.unit.dp
import com.example.myapplication.R
import com.example.studentnumber.ui.components.NumericKeypad
import com.example.studentnumber.ui.components.FeedbackText
import com.example.studentnumber.ui.components.SectionTitle
import com.example.studentnumber.ui.components.CustomButton

@Composable
fun GameScreen(navController: NavController, viewModel: GameViewModel) {
    val questions by viewModel.sessionQuestions.collectAsState()
    val answers by viewModel.sessionAnswers.collectAsState()
    val currentIndex by viewModel.currentQuestionIndex.collectAsState()
    val userInput by viewModel.userInput.collectAsState()
    val feedback by viewModel.feedback.collectAsState()
    val score by viewModel.score.collectAsState()
    val gameFinished by viewModel.gameFinished.collectAsState()
    var showDialog by remember { mutableStateOf(false) }

    BackHandler(enabled = !gameFinished) {
        showDialog = true
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text(stringResource(R.string.quit_game_title)) },
            text = { Text(stringResource(R.string.quit_game_message)) },
            confirmButton = {
                TextButton(onClick = {
                    showDialog = false
                    navController.popBackStack()
                }) {
                    Text(stringResource(R.string.yes))
                }
            },
            dismissButton = {
                TextButton(onClick = { showDialog = false }) {
                    Text(stringResource(R.string.no))
                }
            }
        )
    }

    if (gameFinished) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionTitle(text = stringResource(R.string.game_over))
            Text(text = stringResource(R.string.score, score, questions.size))
            CustomButton(onClick = { viewModel.startNewGame() }) {
                Text(text = stringResource(R.string.play_again))
            }
            CustomButton(onClick = { navController.popBackStack() }) {
                Text(text = stringResource(R.string.back_to_menu))
            }
        }
    } else {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionTitle(text = stringResource(R.string.question_number, currentIndex + 1, questions.size))
            Text(text = questions.getOrNull(currentIndex) ?: "")
            Spacer(modifier = Modifier.height(16.dp))
            Text(text = userInput, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            NumericKeypad(
                onNumberClick = { viewModel.inputNumber(it) },
                onClear = { viewModel.clearInput() },
                onSubmit = { viewModel.submitAnswer() }
            )
            Spacer(modifier = Modifier.height(8.dp))
            FeedbackText(text = feedback)
        }
    }
}
