package com.example.gurujiastro.core.presentation.auth.authUiCommpnetns

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.rememberNavController
import com.example.gurujiastro.core.presentation.auth.LoginScreen
import com.example.gurujiastro.ui.theme.Blue40
import com.example.gurujiastro.ui.theme.Green40

@Composable
fun SignInButton(onSignInAstrologerButtonClick: () -> Unit) {
    val uri = LocalUriHandler.current

    Column(
        modifier = Modifier
            .fillMaxWidth() ,
//        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "India's Astrologers \n Platform",
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center,
            fontFamily = androidx.compose.ui.text.font.FontFamily.Monospace,
            fontSize = 20.sp,
            color = Color.Gray,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.height(70.dp))
        OutlinedButton(

            onClick = { onSignInAstrologerButtonClick() },

            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
                .padding(horizontal = 10.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(
                Green40
            )
        ) {
            Text(text = "Sign in as Astrologer", fontWeight = FontWeight.Bold, fontSize = 18.sp)
        }

        Spacer(modifier = Modifier.height(15.dp))
        OutlinedButton(
            onClick = {


            },
            shape = RoundedCornerShape(10),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp)
                .height(50.dp),
            colors = ButtonDefaults.buttonColors(
                Color.LightGray
            )
        ) {
            Text(
                "Sign in as User",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = Color.White
            )
        }
        Spacer(modifier = Modifier.height(15.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = "Want register as an Astrologer  ",
                fontSize = 15.sp,
                color = Color.Gray
            )

            Text(
                text = "Click Here",
                fontSize = 15.sp,
                style = TextStyle(
                    textDecoration = TextDecoration.Underline
                ),
                fontWeight = FontWeight.Bold,
                color = Blue40,
                modifier = Modifier.clickable {
                    uri.openUri("https://docs.google.com/forms/d/e/1FAIpQLSca4laEHleApaVg1OnaowMCk7heaA5TLllghTBnfWNu9dfEIQ/viewform?usp=send_form")

                }
            )
        }
    }
}
