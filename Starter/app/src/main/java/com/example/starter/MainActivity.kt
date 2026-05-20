package com.example.starter

import android.R.attr.fontWeight
import android.adservices.topics.Topic
import android.os.Bundle
import android.view.Display
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.absolutePadding
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.paddingFrom
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.waterfallPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.focus.onFocusEvent
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.starter.ui.theme.StarterTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {




        }
    }
}

@Composable
fun FirstUI(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Gray),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
    ){
        Text(
            "Chisom",
            fontSize = 20.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold

            )
    }

    Row(
        modifier = modifier
            .fillMaxSize(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
    ){
        Text(
            "",
            fontSize = 20.sp,
            color = Color.White,
            fontWeight = FontWeight.Bold

            )
    }
}

@Composable
fun RowScope.Navigation(modifier: Modifier = Modifier, name: String, strokeValue: Int, colorValue: Color){

        Column(
            modifier = Modifier
                .fillMaxHeight()
                .weight(1f)

                .drawBehind {

                    val strokeWidth = strokeValue.dp.toPx()

                    drawLine(
                        color = Color.Blue,
                        start = Offset(0f, size.height),
                        end = Offset(size.width, size.height),
                        strokeWidth = strokeWidth
                    )
                },
//                Modifier.onFocusEvent()
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally,

            ) {
            Text(

                text = name,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium,
                color = colorValue


            )

    }
}

@Composable
fun TopBarUI(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
    ) { 
        Row(
            horizontalArrangement= Arrangement.SpaceBetween,
            verticalAlignment= Alignment.CenterVertically,
            modifier = modifier
                .height(45.dp)
                .fillMaxWidth()
                .background(color = Color(37,37,37))
                .padding(10.dp,0.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.my_image),
                contentDescription = "Profile Icon",
                modifier = modifier
                    .size(35.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .border(1.dp, Color.Gray, RoundedCornerShape(20.dp)),
                contentScale= ContentScale.Crop,

            )

            Image(
                painter = painterResource(R.drawable.dribble_logo),
                contentDescription = "Profile Icon",
                modifier = modifier
//                    .padding(4.dp),
                    .height(25.dp),
//                    .size(30.dp),
//                    .clip(RoundedCornerShape(20.dp))
//                    .border(1.dp, Color.Gray, RoundedCornerShape(20.dp)),
                contentScale= ContentScale.FillHeight,

            )

            Image(
                painter = painterResource(id = R.drawable.round_search_24_topbar),
                contentDescription= "Example image",
                modifier = Modifier
                    .size(35.dp),

//                    .clip(RoundedCornerShape(50.dp))
//                    .border(2.dp, Color.Gray, RoundedCornerShape(50.dp)),
                contentScale= ContentScale.Crop,
            )
        }

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = modifier
                .height(45.dp)
                .fillMaxWidth()
                .background(color = Color.White)
                .padding(10.dp, 0.dp)
        ) {
            Navigation(Modifier, "Following", 5, Color.Black)
            Navigation(Modifier, "Popular", 0, Color.Gray)
            Navigation(Modifier, "Recent", 0, Color.Gray)
        }
    }
}

@Composable
fun SecondUI(modifier: Modifier = Modifier){
    Row(
        modifier = modifier
            .height(70.dp)
            .padding(0.dp)
            .fillMaxSize()
            .fillMaxHeight()
            .background(color = Color(68, 113, 198), shape = RoundedCornerShape(0.dp,0.dp,22.dp, 22.dp)),
        horizontalArrangement= Arrangement.SpaceEvenly,
        verticalAlignment= Alignment.CenterVertically

    ) {

//        HOME
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.round_home_24),
                contentDescription= "Example image",
                modifier = Modifier
                    .size(24.dp),
//                    .clip(RoundedCornerShape(50.dp))
//                    .border(2.dp, Color.Gray, RoundedCornerShape(50.dp)),
                contentScale= ContentScale.Crop,
            )
            Text(text = "Home", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.White)
        }

//        SEARCH

        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Image(
                painter = painterResource(id = R.drawable.round_search_24),
                contentDescription= "Example image",
                modifier = Modifier
                    .size(24.dp),
//                    .clip(RoundedCornerShape(50.dp))
//                    .border(2.dp, Color.Gray, RoundedCornerShape(50.dp)),
                contentScale= ContentScale.Crop,
            )
            Text(text = "Search", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.White)
        }

//        CATEGORIES
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Image(
                painter = painterResource(id = R.drawable.round_format_list_bulleted_24),
                contentDescription= "Example image",
                modifier = Modifier
                    .size(24.dp),
//                    .clip(RoundedCornerShape(50.dp))
//                    .border(2.dp, Color.Gray, RoundedCornerShape(50.dp)),
                contentScale= ContentScale.Crop,
            )
            Text(text = "Categories", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.White)
        }

//        CART
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Image(
                painter = painterResource(id = R.drawable.outline_shopping_cart_24),
                contentDescription= "Example image",
                modifier = Modifier
                    .size(24.dp),
//                    .clip(RoundedCornerShape(50.dp))
//                    .border(2.dp, Color.Gray, RoundedCornerShape(50.dp)),
                contentScale= ContentScale.Crop,
            )
            Text(text = "Cart", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.White)
        }

//        ACCOUNT
        Column(
            modifier = modifier,
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            Image(
                painter = painterResource(id = R.drawable.outline_person_outline_24),
                contentDescription= "Example image",
                modifier = Modifier
                    .size(24.dp),
//                    .clip(RoundedCornerShape(50.dp))
//                    .border(2.dp, Color.Gray, RoundedCornerShape(50.dp)),
                contentScale= ContentScale.Crop,
            )
            Text(text = "Account", fontSize = 16.sp, fontWeight = FontWeight.Medium, color = Color.White)
        }
    }
}

@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun ScaffoldUI(modifier: Modifier = Modifier){
    Scaffold(
        topBar = {
            TopBarUI()

        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {}
            ) {
                Text(".")
            }
        },
        bottomBar = {
            BottomAppBar(
                windowInsets = WindowInsets(0.dp, 0.dp, 0.dp, 0.dp),
                modifier = modifier
                    .padding(0.dp),
                content = {
                    SecondUI()
                }
            )
        }

    ) {
        paddingValues -> FirstUI(modifier.padding(paddingValues))
    }
}

@Composable
fun Assignment(modifier: Modifier = Modifier){
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp),
//            .background(Color(68, 113, 198)),
            horizontalAlignment = Alignment.CenterHorizontally


    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .height(120.dp)
                .border(2.dp, Color.Gray, RoundedCornerShape(15.dp)),

            horizontalArrangement= Arrangement.SpaceEvenly,
            verticalAlignment= Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.my_image),
                contentDescription= "Example image",
                modifier = Modifier
                    .size(100.dp)
                    .clip(RoundedCornerShape(50.dp))
                    .border(2.dp, Color.Gray, RoundedCornerShape(50.dp)),
                contentScale= ContentScale.Crop,
                )

            Column(
                modifier = modifier

            ) {
                Text(
                    text = "Diamonds",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(68, 113, 198)
                )
                Text(
                    text = "Wizkid",
                    fontSize = 18.sp,
//                    fontWeight = FontWeight.Bold,
//                    color = Color(68, 113, 198)
                )
            }

            Button(
                onClick = {},
                modifier = modifier
                    .padding(5.dp)
                    .border(2.dp, Color.Gray, RoundedCornerShape(15.dp))
                    .width(100.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)

            ) {

                Text("Play", color= Color.Black, fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}




@Composable
fun ManagingState(modifier: Modifier = Modifier) {
    val words = listOf("DEBBIE", "VICTOR", "DAVID")


    var text by remember { mutableStateOf("") }

    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize()
    ) {


        var heading = Text(words[0], fontSize = 35.sp)


        OutlinedTextField(
            value = text,
            onValueChange = { text = it.uppercase()  },
            label = {
                Text("Enter Your Name: ", color = Color.LightGray)
            }
        )
        if (text in words) {
            Text("You just Typed: Correctly", fontSize = 25.sp)

        } else if (text == ""){
            Text("You just Typed: Nothing", fontSize = 25.sp)
        }
        else {
            Text("You just Typed: Incorrectly", fontSize = 25.sp)
        }



    }
}


@Composable
@Preview(showBackground = true)
fun Display(){
//    FirstUI()
//    Assignment()
//    ScaffoldUI()
//    SecondUI()
//    TopBarUI()
//    ManagingState()
}