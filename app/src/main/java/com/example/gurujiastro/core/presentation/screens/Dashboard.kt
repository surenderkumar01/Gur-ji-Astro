package com.example.gurujiastro.core.presentation.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.example.gurujiastro.R
import com.example.gurujiastro.core.presentation.auth.LoginScreen
import com.example.gurujiastro.core.presentation.auth.authUiCommpnetns.SignInButton
import com.example.gurujiastro.core.presentation.uiCommponents.SetStatusBarColor
import com.example.gurujiastro.ui.theme.Blue40
import com.example.gurujiastro.ui.theme.textColor

@Composable
fun Dashboard(

    navController: NavHostController

) {
    SetStatusBarColor(Blue40)

    var login by remember {

        mutableStateOf(false)

    }

    Box(

        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)

    ) {

        Column(

            modifier = Modifier
                .fillMaxWidth()
                .statusBarsPadding()
                .padding(horizontal = 16.dp).verticalScroll(rememberScrollState()).imePadding(),

            horizontalAlignment =
                Alignment.CenterHorizontally

        ) {

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            Image(

                painter = painterResource(
                    id = R.drawable.logo
                ),

                contentDescription = null,

                modifier = Modifier
                    .size(80.dp)
                    .clip(
                        RoundedCornerShape(100.dp)
                    )
            )

            Spacer(
                modifier = Modifier.height(15.dp)
            )

            Text(

                text = "GURUCOOL",

                fontSize = 25.sp,

                fontWeight = FontWeight.Bold,

                color = Blue40
            )

            Spacer(
                modifier = Modifier.height(10.dp)
            )

            Text(

                text = "FOR ASTROLOGERS ONLY",

                fontSize = 14.sp,

                color = textColor
            )

            Spacer(
                modifier = Modifier.height(0.dp)
            )

            Text(

                text = "By:- Team Guruji",

                color = textColor,

                fontSize = 14.sp
            )

            Spacer(
                modifier = Modifier.height(20.dp)
            )

            Image(

                painter = painterResource(
                    id = R.drawable.guru
                ),

                contentDescription = null,

                modifier = Modifier.size(100.dp)
            )
        }

        AnimatedContent(

            targetState = login,

            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),

            transitionSpec = {

                (

                        slideInHorizontally(

                            initialOffsetX = {

                                    fullWidth ->
                                fullWidth

                            },

                            animationSpec = tween(500)

                        ) +

                                fadeIn(

                                    animationSpec = tween(500)

                                )

                        ).togetherWith(

                        slideOutHorizontally(

                            targetOffsetX = {

                                    fullWidth ->
                                -fullWidth

                            },

                            animationSpec = tween(500)

                        ) +

                                fadeOut(

                                    animationSpec = tween(300)

                                )
                    )
            },

            label = ""

        ) { target ->

            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(

                        bottom =

                            if (!login)
                                230.dp
                            else
                                50.dp
                    ),

                contentAlignment =
                    Alignment.Center

            ) {

                if (target) {

                    LoginScreen(
                        navController
                    )

                } else {

                    SignInButton(

                        onSignInAstrologerButtonClick = {

                            login = true

                        }
                    )
                }
            }
        }
    }}
@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun ShowDashboard() {

    Dashboard(
        rememberNavController()
    )
}