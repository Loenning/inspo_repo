package com.example.studentnumber.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.studentnumber.viewmodel.GameViewModel
import androidx.navigation.NavController
import com.example.myapplication.R
import com.example.studentnumber.ui.components.CustomButton
import com.example.studentnumber.ui.components.SectionTitle
import com.example.studentnumber.ui.components.RadioOptionRow

@Composable
fun PreferencesScreen(navController: NavController, viewModel: GameViewModel) {
    val options = listOf(5, 10, 15)
    var selected by remember { mutableStateOf(viewModel.getNumQuestions()) }
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SectionTitle(text = stringResource(R.string.select_num_questions))
        options.forEach { num ->
            RadioOptionRow(
                selected = selected == num,
                onClick = {
                    selected = num
                    viewModel.setNumQuestions(num)
                },
                label = num.toString()
            )
        }
        CustomButton(onClick = { navController.popBackStack() }) {
            androidx.compose.material3.Text(text = stringResource(R.string.save_and_back))
        }
    }
}
