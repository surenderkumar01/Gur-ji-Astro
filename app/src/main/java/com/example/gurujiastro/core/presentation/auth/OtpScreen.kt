package com.example.gurujiastro.core.presentation.auth

import android.os.Build
import android.util.Log
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onKeyEvent
import androidx.compose.ui.input.key.type
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.gurujiastro.R
import com.example.gurujiastro.core.common.Routes
import com.example.gurujiastro.core.presentation.uiCommponents.Notification
import com.example.gurujiastro.core.presentation.uiCommponents.SetStatusBarColor
import com.example.gurujiastro.core.presentation.uiCommponents.generateOtp
import com.example.gurujiastro.ui.theme.Blue40
import com.example.gurujiastro.ui.theme.textColor

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun OtpScreen(navController: NavHostController, number: String, otp1: String) {

    SetStatusBarColor(Blue40)
    val context = LocalContext.current.applicationContext
    var time = remember {
        mutableStateOf(Long)
    }
    Box {


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .verticalScroll(rememberScrollState())
                .imePadding()
                .statusBarsPadding()
                .padding(10.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
                    .clip(shape = RoundedCornerShape(100))
            )
            Spacer(modifier = Modifier.height(15.dp))
            Text(
                text = "GURUCOOL",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                color = Blue40
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(text = "FOR ASTROLOGERS ONLY", fontSize = 18.sp,color= textColor)
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = "By:- Team Gutuji", fontSize = 18.sp,color= textColor)
            Spacer(modifier = Modifier.height(15.dp))
            Image(
                painter = painterResource(id = R.drawable.guru),
                contentDescription = null,
                modifier = Modifier
                    .size(80.dp)
            )
            Spacer(modifier = Modifier.height(30.dp))
            Text(
                text = "India's Astrologers \n Platform",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontFamily = FontFamily.Monospace,
                fontSize = 20.sp,
                color= textColor,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(45.dp))
            Text(
                text = "Enter OTP:",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Start,
                color= textColor
            )
            val focusRequesters = remember { List(6) { FocusRequester() } }
            val userOtp = remember { mutableStateListOf("", "", "", "", "", "") }
            Row(
                modifier = Modifier
                    .fillMaxWidth()

            ) {
                for (i in 0 until 6) {

                    OutlinedTextField(
                        value = userOtp[i],

                        onValueChange = { otp ->
                            if (otp.length <= 1) {

                                userOtp[i] = otp
                                if (otp.isNotEmpty()) {
                                    if (i < 5) {
                                        focusRequesters[i + 1].requestFocus()
                                    }
                                }
                            }
                        },

                        modifier = Modifier
                            .focusRequester(focusRequesters[i])
                            .onKeyEvent { event ->
                                if (event.key == Key.Backspace && event.type == KeyEventType.KeyDown) {

                                    if (userOtp[i].isEmpty() && i > 0) {

                                        userOtp[i - 1] = ""
                                        focusRequesters[i - 2].requestFocus()
                                    }
                                    true
                                } else {
                                    false
                                }
                            }

                            .width(60.dp)
                            .height(60.dp)
                            .padding(5.dp),

                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Number,
                            imeAction = if (i < 5) ImeAction.Next else ImeAction.Done
                        ),

                        keyboardActions = KeyboardActions(
                            onNext = {
                                if (i < 5) focusRequesters[i + 1].requestFocus()
                            },
                            onDone = {
                                val enteredOtp = userOtp.joinToString("")

                                if (otp1 == enteredOtp) {
                                    navController.navigate(Routes.MAINSCREEN)
                                }
                            }
                        ),

                        singleLine = true
                    )
                }

            }
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "We have sent a code to your mobile",
                    fontSize = 14.sp,
                    color= textColor

                    )
                Text(
                    text = "+91-$number",
                    fontSize = 14.sp,


                    )
            }
            Spacer(modifier = Modifier.height(10.dp))


            var timeLeft by remember { mutableStateOf(30) }
            var reset by remember { mutableStateOf(false) }
            Log.d("TAGE_REC0", "HELLO")


            LaunchedEffect(reset) {
                while (timeLeft > 0) {
                    kotlinx.coroutines.delay(1000L) // 1 sec delay
                    timeLeft--
                }
            }

            val text = if (timeLeft != 0) "Resend OTP in ${timeLeft} sec" else "Resend OTP"
            Text(
                text = text,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        if (timeLeft == 0) {
                            timeLeft = 60
                            reset=!reset
                            val data = generateOtp()
                            Notification(data, context)
                        }
                    },

                fontSize = 15.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.End,
                color = Blue40
            )

            Log.d("OTP_", "${otp1} ${userOtp.joinToString("")}")
            Spacer(modifier = Modifier.height(27.dp))
            val context = LocalContext.current.applicationContext
            val enteredOtp = userOtp.joinToString("")
            OutlinedButton(
                onClick = {
                    if (enteredOtp.isEmpty()) {
                        Log.d("OTP_", "user is empty")
                        Toast.makeText(context, "user is empty", Toast.LENGTH_SHORT).show()

                    } else if (otp1 != enteredOtp) {
                        Log.d("OTP_", "${otp1} ${userOtp.joinToString()}")
                        Toast.makeText(context, "user otp is wrong", Toast.LENGTH_SHORT).show()

                    } else if (otp1.equals(enteredOtp)) {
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
                    Color.Gray
                )
            ) {
                Text(
                    "Verify OTP",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(10.dp))
            OutlinedButton(
                onClick = {

                },
                shape = RoundedCornerShape(10),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp)
                    .height(50.dp),
                colors = ButtonDefaults.buttonColors(
                    Color.LightGray
                )
            ) {
                Text(
                    "Sign In as User",
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp,
                    color = Color.White
                )
            }


        }

    }
}