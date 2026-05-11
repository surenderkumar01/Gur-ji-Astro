package com.example.gurujiastro.core.presentation.auth

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.gurujiastro.R
import com.example.gurujiastro.core.common.Routes
import com.example.gurujiastro.core.presentation.uiCommponents.SetStatusBarColor
import com.example.gurujiastro.core.presentation.uiCommponents.ToastMessage
import com.example.gurujiastro.ui.theme.Blue40
import com.example.gurujiastro.ui.theme.textColor

@Composable
fun ForgetPasswordScreen(navController: NavHostController) {
    val context = LocalContext.current
    SetStatusBarColor(Blue40)
    var number by remember { mutableStateOf("") }
    Box() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .imePadding()
                .background(Color.White)
                .statusBarsPadding()
                .padding(20.dp),
//            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(15.dp))
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = null,
                modifier = Modifier
                    .height(80.dp)
                    .clip(shape = RoundedCornerShape(100))
            )
            Spacer(modifier = Modifier.height(15.dp))
            Text(
                text = "GURUCOOL",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Blue40
            )
            Spacer(modifier = Modifier.height(15.dp))
            Text(text = "FOR ASTROLOGERS ONLY", fontSize = 18.sp, color = textColor)
            Spacer(modifier = Modifier.height(10.dp))
            Text(text = "By:- Team Gutuji", fontSize = 16.sp, color = textColor)
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "1 of 3",
                fontSize = 16.sp,
                color = textColor,
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(
                    textDecoration = TextDecoration.Underline

                )
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = buildAnnotatedString {
                    append("Verify your ")
                    withStyle(
                        style = SpanStyle
                            (fontWeight = FontWeight.Bold)
                    ) {
                        append("Identity")
                    }
                    append(" Type in your ")

                    withStyle(

                        style = SpanStyle(

                            fontWeight = FontWeight.Bold

                        )
                    ) {

                        append("phone number")

                    }
                },
                fontSize = 17.sp,

                color = textColor,

                modifier = Modifier.fillMaxWidth()

            )

            Spacer(modifier = Modifier.height(50.dp))
            Text(
                text = "Phone No.",
                fontSize = 15.sp,
                modifier = Modifier
                    .fillMaxWidth(),
                textAlign = TextAlign.Start,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(7.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()

            ) {
                OutlinedTextField(
                    value = "+91",

                    onValueChange = {},
                    readOnly = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier
                        .width(70.dp)
                        .height(52.dp)
                )

                OutlinedTextField(
                    value = number,
                    onValueChange = {
                        if (number.length <= 10 && it.all { char ->
                                char.isDigit()
                            }) {
                            number = it
                        }
                    },
//                    },
//                    textStyle = TextStyle(fontFamily = FontFamily.Monospace),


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
                        .height(52.dp)
                        .padding(horizontal = 10.dp)
                )

            }
            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "We will  send you a one-time verification code through SMS",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 15.sp,
                color = textColor

            )
            Spacer(modifier = Modifier.height(40.dp))
            OutlinedButton(
                onClick = {
                    if (number.isEmpty()) {

                        Toast.makeText(
                            context,
                            "Please enter yoyr mobile number",
                            Toast.LENGTH_SHORT
                        ).show()
//                        ToastMessage("Please enter yoyr mobile number")
                        return@OutlinedButton
                    } else {
                        navController.navigate(Routes.OTPSCREEN)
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
                        Color.LightGray
                    }
                )
            ) {
                Text(
                    "Get OTP",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.White
                )
            }
            Spacer(modifier = Modifier.height(5.dp))
            Text(
                text = "By joining Gurucool you agree to our\n Term of Services",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontSize = 14.sp,
                color = textColor
            )
            Spacer(modifier = Modifier.height(20.dp))
            OutlinedButton(
                onClick = {


                },
                shape = RoundedCornerShape(10),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    if (number.length >= 10) {
                        Blue40
                    } else {
                        Color.LightGray
                    }
                )
            ) {
                Text(
                    "Sign In as User",
                    fontWeight = FontWeight.Bold,
                    fontSize = 18.sp,
                    color = Color.White
                )
            }

        }
    }
}