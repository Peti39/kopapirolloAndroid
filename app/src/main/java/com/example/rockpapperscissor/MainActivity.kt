package com.example.rockpapperscissor

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.rockpapperscissor.ui.theme.RockPapperScissorTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme{
                Kopapirollo()
            }

            }
        }
    }




private var score = 0

private var bColor = Color.White




@Composable
fun Kopapirollo(){
    var playerTipp by remember { mutableStateOf(0) }
    var enemyTipp by remember { mutableStateOf(0) }
    var choices = listOf("kő","papír","olló")
    var result by remember { mutableStateOf("") }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(bColor),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

    ) {
        Text("Kő Papír Olló")
        Button(
            onClick = {
                enemyTipp = Random.nextInt(0,3)
                result = tipp(0, enemyTipp )
                playerTipp = 0
            }
        ) {
            Text("Kő")
        }
        Button(
            onClick = {
                enemyTipp = Random.nextInt(0,3)
                result = tipp(1,enemyTipp)
                playerTipp = 1
            }
        ) {
            Text("Papír")
        }
        Button(
            onClick = {
                enemyTipp = Random.nextInt(0,3)
                result = tipp(2,enemyTipp)
                playerTipp = 2
            }
        ) {
            Text("Olló")
        }
        Text("plaxer tipp: ${choices[playerTipp]}")
        Text("computer tipp: ${choices[enemyTipp]}")
        Text("Eredmény: ${result}")
        Text("Score${score}")
    }
}


fun tipp(playerTipp : Int, enemyTipp : Int): String {
    if(playerTipp == enemyTipp){
        bColor = Color.Gray
        return "same"

    }else if((playerTipp == 0 && enemyTipp == 2)||(playerTipp == 1 && enemyTipp == 0)||(playerTipp == 2 && enemyTipp == 1)){
        bColor = Color.Green
        score += 1
        return "win"
    }else{
        bColor = Color.Red
        return "lose"
    }
    //return ""
}

