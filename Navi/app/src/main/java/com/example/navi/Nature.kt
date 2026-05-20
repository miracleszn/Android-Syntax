package com.example.navi

import android.R.attr.shape
import android.R.attr.text
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.runtime.remember
//import androidx.compose.ui.Alignment
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign

//import java.lang.reflect.Modifier


@Composable
fun TextBox(modifier: Modifier = Modifier, textValue: String){



    Text(
        textValue,
        fontSize = 20.sp
    )

    OutlinedTextField(
        value = String(),
        onValueChange = {  },
        label = {  },

        placeholder = {
            Text("example@gmial.com", color = Color.LightGray)
        },
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 25.dp)
            .background(color = Color(0xFFFFFF), shape = RoundedCornerShape(20.dp))

    )
}

@Composable
fun LoginFrame(modifier: Modifier = Modifier){

    Box(


        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF008744)),


    ){
        Image(
            painter = painterResource(id = R.drawable.the_transparent),
            contentDescription= "Example image",
            modifier = Modifier
                .align(Alignment.TopCenter)
                .size(350.dp),

//                .clip(RoundedCornerShape(50.dp))
//                .border(2.dp, Color.Gray, RoundedCornerShape(50.dp)),
            contentScale= ContentScale.Crop,
        )

        Column(
            modifier = modifier
                .fillMaxWidth()
                .height(450.dp)
                .align(Alignment.BottomEnd)
                .background(color = Color.White, shape = RoundedCornerShape(24.dp,24.dp,0.dp, 0.dp))
                .padding(vertical = 30.dp, horizontal = 20.dp)

            ) {
            Row(
                modifier = modifier
                    .padding(bottom = 40.dp)
            ) {
                Text(
                    "Don't have an account? ",
                    color = Color.Gray,
                    fontSize = 20.sp
                )
                Text(
                    "Sign up",
                    color = Color(0xFF008744),
                    textDecoration = TextDecoration.Underline,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold

                )
            }


            TextBox(modifier = modifier, "Email")
            TextBox(modifier = modifier, "Password")

            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF008744)),
                modifier = modifier
                    .fillMaxWidth()
                    .height(45.dp)



            ) {
                Text("Sign In")
            }

            Text(
                "Forgot Password?",
                color = Color(0xFF008744),
                textDecoration = TextDecoration.Underline,
                fontSize = 20.sp,
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.SemiBold,
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 30.dp)


            )

        }
    }
}

@Preview(showBackground = true)
@Composable
fun RenderNature(){
    LoginFrame()
}