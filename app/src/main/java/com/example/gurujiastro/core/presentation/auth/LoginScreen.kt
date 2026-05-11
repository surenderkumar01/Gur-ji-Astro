package com.example.gurujiastro.core.presentation.auth

import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.gurujiastro.core.common.Routes
import com.example.gurujiastro.core.presentation.uiCommponents.SetStatusBarColor
import com.example.gurujiastro.core.presentation.uiCommponents.generateOtp
import com.example.gurujiastro.ui.theme.Blue40
import com.example.gurujiastro.ui.theme.textColor
import kotlin.text.isEmpty

@Composable
fun LoginScreen(navController: NavHostController) {

    SetStatusBarColor(Blue40)

    val generatedOpt = generateOtp()
    val otp = "123456"
    val userOpt = remember { mutableStateListOf("", "", "", "", "", "") }
    val uri = LocalUriHandler.current
    Box {
        var number by remember { mutableStateOf("") }
        Column(
            modifier = Modifier.fillMaxWidth()  ,
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = "Phone No.",
                fontSize = 15.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp),
                textAlign = TextAlign.Start,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(7.dp))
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
                        .height(52.dp)
                )
                OutlinedTextField(

                    value = number,

                    onValueChange = {

                        if (

                            it.length <= 10 &&

                            it.all { char ->

                                char.isDigit()

                            }

                        ) {

                            number = it

                        }
                    },

                    maxLines = 1,

                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number
                    ),

                    textStyle = TextStyle(

                        fontSize = 18.sp,

                        fontWeight = FontWeight.SemiBold,

                        letterSpacing = 2.sp
                    ),

                    placeholder = {

                        Text(

                            text = "Phone Number",

                            fontSize = 16.sp,

                            fontFamily = FontFamily.Monospace,

                            fontWeight = FontWeight.Bold,

                            color = Color.Gray,

                            letterSpacing = 2.sp
                        )
                    },

                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp)
                        .padding(horizontal = 10.dp)
                )

            }
            Spacer(modifier = Modifier.height(25.dp))
            Text(
                text = "PIN",
                fontSize = 15.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 10.dp),
                textAlign = TextAlign.Start,
                fontWeight = FontWeight.Bold,
            )
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp)
            ) {
//                FocusRequester()

                val focusRequesters = remember { List(6) { FocusRequester() } }
                userOpt.forEachIndexed { i, value ->

                    OutlinedTextField(
                        value = value,
                        onValueChange = { otp ->
                            if (otp.length <= 1) {
                                userOpt[i] = otp
                                if (i < 5 && otp.isNotEmpty()) {
                                    focusRequesters[i + 1].requestFocus()
                                } else if (i > 0 && (otp.isEmpty() || userOpt[i].isEmpty())) {
                                    userOpt[i] = ""
                                    focusRequesters[i - 1].requestFocus()
                                }
                                Log.d("TAG_CHECK_NUMBER", "${userOpt[i]} ${i.toString()} ${value}")
                            }
                        },
                        modifier = Modifier
                            .width(60.dp)
                            .focusRequester(focusRequesters[i])
                            .height(60.dp)
                            .padding(5.dp),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                        keyboardActions = KeyboardActions(onNext = { ImeAction.Next }),
                        colors = TextFieldDefaults.colors(
                            unfocusedContainerColor = Color.White,
                            unfocusedIndicatorColor = Blue40,
                            focusedIndicatorColor = Color.Green
                        )
                    )
                }


            }


            Text(
                text = "Forget PIN",
                textAlign = TextAlign.Center,
                color= textColor,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        navController.navigate(Routes.FORGET_PASSWORD)
                    }
            )
            Spacer(modifier = Modifier.height(25.dp))
            val color: Color = if (number.length <= 10) {
                Color.LightGray
            } else {
                Color.Blue
            }
            val context = LocalContext.current.applicationContext
            OutlinedButton(
                onClick = {
                    if (userOpt.isEmpty()) {
                        Log.d("TAG", "userOpt is empty")
                    } else if (otp.equals(userOpt.joinToString())) {
                        Log.d("TAG", "userOpt is not equels")
                    } else {
                        navController.navigate(Routes.MAINSCREEN) {
                            popUpTo(navController.graph.startDestinationId) {
                                inclusive = true

                            }
//                            launchSingleTop = true

                        }
                        Toast.makeText(context, "Login Successfull", Toast.LENGTH_SHORT).show()
                    }


                },
                shape = RoundedCornerShape(10),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 30.dp)
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    color
                )
            ) {
                Text("Submit", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = Color.White)
            }
            Text(
                text = "By Joining GuruCool ,you agree to our Terms of\n Service",
                modifier = Modifier.fillMaxWidth(),
                fontSize = 13.sp,
                color= textColor,
                textAlign = TextAlign.Center,
            )
            Spacer(modifier = Modifier.height(15.dp))
            Text(
                text = "Login with OTP",
                color= textColor,
                style = TextStyle(
                    textDecoration = TextDecoration.Underline
                ),
                modifier = Modifier.clickable {
                    navController.navigate(Routes.ByOtpSignIn)
                }
            )


            Row(
                modifier = Modifier.padding(top = 20.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Want register as an Astrologer  ",
                    fontSize = 15.sp,
                    color= textColor
                )

                Text(
                    text = "Click Here",
                    fontSize = 15.sp,
                    style = TextStyle(
                        textDecoration = TextDecoration.Underline
                    ),
                    fontWeight = FontWeight.Bold,
                    color = Blue40, modifier = Modifier.clickable {
                        uri.openUri("https://docs.google.com/forms/d/e/1FAIpQLSca4laEHleApaVg1OnaowMCk7heaA5TLllghTBnfWNu9dfEIQ/viewform?usp=send_form")
                    }
                )
            }
        }

    }

}





