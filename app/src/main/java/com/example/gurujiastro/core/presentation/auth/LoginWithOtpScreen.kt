package com.example.gurujiastro.core.presentation.auth

import android.app.Activity
import android.util.Log
import android.widget.Toast
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.gurujiastro.R
import com.example.gurujiastro.core.common.Routes
import com.example.gurujiastro.core.presentation.screens.Dashboard
import com.example.gurujiastro.core.presentation.uiCommponents.Notification
import com.example.gurujiastro.core.presentation.uiCommponents.SetStatusBarColor
import com.example.gurujiastro.core.presentation.uiCommponents.generateOtp
import com.example.gurujiastro.ui.theme.Blue40
import com.example.gurujiastro.ui.theme.textColor
import kotlin.text.isEmpty

@Composable
fun LoginWithOtpScreen(navController: NavHostController) {

    SetStatusBarColor(Blue40)
    var isFocused by remember { mutableStateOf(false) }

    val offsetLeftx by animateDpAsState(
        targetValue = if (isFocused) (-100.dp) else 0.dp,
        animationSpec = tween(800), label = ""
    )

    val offsetLeftY by animateDpAsState(
        targetValue = if (isFocused) 10.dp else 0.dp,
        animationSpec = tween(800), label = ""
    )


    val offsetRightX by animateDpAsState(
        targetValue = if (isFocused) (100).dp else 0.dp,
        animationSpec = tween(800), label = ""
    )

    val offsetRightY by animateDpAsState(
        targetValue = if (isFocused) (-175).dp else 0.dp,
        animationSpec = tween(800), label = ""
    )
    val offsetbottumX by animateDpAsState(
        targetValue = if (isFocused) (0).dp else 0.dp,
        animationSpec = tween(800), label = ""
    )

    val offsetbottumY by animateDpAsState(
        targetValue = if (isFocused) (-150).dp else 0.dp,
        animationSpec = tween(800), label = ""
    )

    val context = LocalContext.current.applicationContext
    SetStatusBarColor(Blue40)
    var generateOtp: String
    var number by remember { mutableStateOf("") }
    Box {


        Column(
            modifier = Modifier
                .fillMaxSize().background(Color.White)
                .statusBarsPadding()
                .padding(10.dp),
//            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))


            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(x = offsetLeftx, y = offsetLeftY)
                    .padding(10.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = null,
                    modifier = if (!isFocused) Modifier
                        .size(80.dp)
                        .clip(shape = RoundedCornerShape(100)) else Modifier
                        .size(70.dp)
                        .clip(shape = RoundedCornerShape(100))
                )
                Spacer(modifier = if (!isFocused) Modifier.height(15.dp) else Modifier.height(1.dp))
                Text(
                    text = "GURUCOOL",
                    fontSize = if (!isFocused) 25.sp else 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Blue40
                )
                Spacer(modifier = if (!isFocused) Modifier.height(20.dp) else Modifier.height(1.dp))
                Text(text = "FOR ASTROLOGERS ONLY", fontSize = if (!isFocused) 18.sp else 14.sp,color= textColor)
                Spacer(modifier = if (!isFocused) Modifier.height(20.dp) else Modifier.height(1.dp))
                Text(text = "By:- Team Gutuji", fontSize = if (!isFocused) 18.sp else 14.sp,color= textColor)
            }


            Spacer(modifier = Modifier.height(15.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(x = offsetRightX, offsetRightY)
                    .padding(10.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Image(
                    painter = painterResource(id = R.drawable.guru),
                    contentDescription = null,
                    modifier = if (!isFocused) Modifier
                        .size(100.dp)
                    else Modifier
                        .size(90.dp)

                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "India's Astrologers \n Platform",
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    fontFamily = FontFamily.Monospace,
                    fontSize = if (!isFocused) 20.sp else 15.sp,
                    color = Color.Gray,
                    fontWeight = FontWeight.Bold
                )

            }
            Spacer(modifier = if (!isFocused) Modifier.height(45.dp) else Modifier.height(4.dp))

            Column(

                modifier = Modifier
                    .fillMaxWidth()
                    .offset(x = offsetbottumX, offsetbottumY)
                    .padding(10.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 10.dp)
                ) {
                    OutlinedTextField(
                        value = "+91",

                        onValueChange = {},
                        readOnly = true,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        modifier = Modifier
                            .width(70.dp)
                            .height(55.dp)
                    )

                    OutlinedTextField(
                        value = number,
                        onValueChange = {
                        if (it.length <= 10 && it.all {char->
                            char.isDigit()
                            }) {
                            number = it
                        }
                        },
                        textStyle = TextStyle(
                            fontFamily = FontFamily.Monospace,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.Gray,
                            letterSpacing = 2.sp
                        ),
                        maxLines = 1,
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        placeholder = {
                            Text(
                                text = "Phone Number",
                                fontSize = 20.sp,
                                style = TextStyle(fontFamily = FontFamily.Serif),
                                fontFamily = FontFamily.Monospace,
                                fontWeight = FontWeight.Bold,
                                color = Color.Gray
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(55.dp)
                            .onFocusChanged { isFocused = it.isFocused }
                            .padding(start = 10.dp)
                    )

                }
                Spacer(modifier = Modifier.height(25.dp))

                Text(
                    text = "We will send you a one-time verification code through SMS",
                    fontSize = 15.sp,
                    color= textColor,
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(27.dp))

                OutlinedButton(
                    onClick = {
                        if (number.isEmpty()) {
                            Toast.makeText(
                                context,
                                "Please enter your mobile number",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else if (number.length < 10) {
                            Toast.makeText(
                                context,
                                "Mobile number is not complete?",
                                Toast.LENGTH_SHORT
                            ).show()
                        } else {
                            generateOtp = generateOtp()
                            print("OTP$generateOtp")
                            Log.d("OTP_", generateOtp)
                            Notification(generateOtp, context)
                            navController.navigate("${Routes.OTPSCREEN}/$number/$generateOtp")
                        }
                    },
                    shape = RoundedCornerShape(10),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 30.dp)
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        if (number.length >= 10) {
                            Blue40
                        } else {
                            Color.Gray
                        }
                    )
                ) {
                    Text(
                        "Submit",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color.White
                    )
                }

            }
        }

    }

}


@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun ShowDashboard() {

    LoginWithOtpScreen(
        rememberNavController()
    )
}