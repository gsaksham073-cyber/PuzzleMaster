
package com.example.puzzlemaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PuzzleGame()
        }
    }
}

@Composable
fun PuzzleGame() {
    var number by remember { mutableIntStateOf(Random.nextInt(1, 101)) }
    var guess by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Guess a number between 1 and 100!") }
    var score by remember { mutableIntStateOf(0) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("🧩 PUZZLE MASTER", fontSize = 30.sp)
            Spacer(Modifier.height(20.dp))
            Text("Score: $score", fontSize = 22.sp)
            Spacer(Modifier.height(20.dp))
            Text(message, fontSize = 18.sp)
            Spacer(Modifier.height(20.dp))

            OutlinedTextField(
                value = guess,
                onValueChange = { guess = it },
                label = { Text("Enter your guess") }
            )

            Spacer(Modifier.height(16.dp))

            Button(onClick = {
                val value = guess.toIntOrNull()
                message = when {
                    value == null || value !in 1..100 ->
                        "Enter a number from 1 to 100!"
                    value < number -> "Too low! Try again 👇"
                    value > number -> "Too high! Try again 👆"
                    else -> {
                        score += 10
                        number = Random.nextInt(1, 101)
                        guess = ""
                        "Correct! +10 points 🎉 New number!"
                    }
                }
            }) {
                Text("CHECK ANSWER")
            }

            Spacer(Modifier.height(12.dp))

            Button(onClick = {
                number = Random.nextInt(1, 101)
                guess = ""
                message = "New puzzle! Guess again."
            }) {
                Text("NEW GAME")
            }
        }
    }
}
