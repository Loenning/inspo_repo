package com.example.studentnumber.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.myapplication.R
import com.example.studentnumber.ui.components.CustomButton

@Composable
fun StartScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        CustomButton(onClick = { navController.navigate("game") }) {
            androidx.compose.material3.Text(text = stringResource(R.string.start_game))
        }
        CustomButton(onClick = { navController.navigate("preferences") }) {
            androidx.compose.material3.Text(text = stringResource(R.string.preferences))
        }
        CustomButton(onClick = { navController.navigate("about") }) {
            androidx.compose.material3.Text(text = stringResource(R.string.about))
        }
    }
}
