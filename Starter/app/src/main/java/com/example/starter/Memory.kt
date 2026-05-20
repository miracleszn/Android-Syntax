package com.example.starter

import android.widget.Toast
import androidx.compose.ui.platform.LocalContext
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun ParentHolder() {
    val fredoka = FontFamily(
        Font(R.font.fredoka)
    )

    val Poppins = FontFamily(
        Font(R.font.poppins_bold)
    )
    val currentGameData = remember { ('A'..'Z').shuffled().take(9).toCharArray() }
    val nineNumber = remember { listOf(1, 2, 3, 4, 5, 6, 7, 8, 9).shuffled() }
    val (startState, setStartState) = remember { mutableStateOf(false) }
    val (letter, setLetter) = remember  { mutableStateOf("") }
    val (result, setResult) = remember { mutableStateOf("") }

    @Composable
    fun Prompt(modifier: Modifier = Modifier){
        Text(
            "$result",
            fontSize = 30.sp,
            color = Color.White

        )
    }

    fun onStartGame(){
        setStartState(true)
        setLetter(currentGameData.random().toString())
    }

    @Composable
    fun RowScope.EachBox(modifier: Modifier = Modifier, colorValue: Long, index: Int) {

        Column(
//            onClick = { },
            modifier = modifier
                .fillMaxHeight()
                .background(Color(colorValue))
                .border(0.5.dp, Color(0xFF0F172A))
                .clickable{
//                    Toast.makeText(context, "${currentGameData.indexOf(letter[0])}", Toast.LENGTH_SHORT).show()
//                    Toast.makeText(context, "${nineNumber.indexOf(nineNumber[index])}", Toast.LENGTH_SHORT).show()
                    var loml = currentGameData.indexOf(letter.first())
                    var lol = nineNumber.indexOf(nineNumber[index])
                    if (loml == lol ){
                        setResult("You are Correct $loml $lol")
                    } else {
                        setResult("You are Incorrect $loml $lol")
                    }
                }
                .weight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            if (startState == false){
                Text(
                    text = currentGameData[index].toString(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium
                )
            } else {
                Text(
                    text = nineNumber[index].toString(),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Medium
                )
            }


        }
    }

    @Composable
    fun Grid3x3(modifier: Modifier = Modifier) {



        Column(
            modifier = modifier
                .fillMaxWidth()
                .border(2.dp, Color.Black)
                .padding(30.dp)
        ) {
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(Color(0xFF243B55))
                    .border(1.dp, Color(0xFF0F172A))
            ) {
                EachBox(colorValue = 0xFFF97316, index = 1)
                EachBox(colorValue = 0xFFA855F7, index = 2)
                EachBox(colorValue = 0xFF06B6D4, index = 3)
            }

            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(Color(0xFF243B55))
                    .border(1.dp, Color(0xFF0F172A))
            ) {
                EachBox(colorValue = 0xFFEC4899, index = 4)
                EachBox(colorValue = 0xFF22C55E, index = 5)
                EachBox(colorValue = 0xFF3B82F6, index = 6)
            }

            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(Color(0xFF243B55))
                    .border(1.dp, Color(0xFF0F172A))
            ) {
                EachBox(colorValue = 0xFFEF4444, index = 7)
                EachBox(colorValue = 0xFFEAB308, index = 8)
                EachBox(colorValue = 0xFFA855F7, index = 0)
            }

            Button(
                onClick = { onStartGame() },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF22C55E)),
                shape = RoundedCornerShape(16.dp),
                modifier = modifier
                    .padding(0.dp, 15.dp)
                    .height(60.dp)
                    .fillMaxWidth(),

                ) {
                Text(text = "START", color = Color.White, fontSize = 18.sp, fontFamily = Poppins)
            }
        }
    }





    @Composable
    fun Game(modifier: Modifier = Modifier) {




        Column(
//        verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = modifier
                .fillMaxSize()
                .background(Color(0xFF0F172A))
        ) {
            Image(
                painter = painterResource(R.drawable.game_logo),
                contentDescription = "Profile Icon",
                modifier = modifier
                    .size(200.dp),
//                .clip(RoundedCornerShape(20.dp))
//                .border(1.dp, Color.Gray, RoundedCornerShape(20.dp)),
                contentScale = ContentScale.Crop,

                )

            Column(
                verticalArrangement = Arrangement.Center,
                modifier = modifier
                    .height(170.dp)
            ) {
                Text(
                    "Find Letter\n${letter}",
                    textAlign = TextAlign.Center,
                    fontSize = 34.sp,
                    fontFamily = fredoka,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
            Prompt()

            Grid3x3()


        }
    }

    Game()
}

@Composable
@Preview(showBackground = true)
fun DisplayGame(){
 ParentHolder()
}