package com.example.spendwise_expensetrackerapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(navController: NavHostController) {

    LaunchedEffect(Unit) {
        delay(1000) // 1 second delay
        navController.navigate("HomeScreen") {
            popUpTo("SplashScreen") { inclusive = true } // Remove Splash from back stack
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF8E2DE2))
    ) {


        Image(
            painter = painterResource(id = R.drawable.mainlogo),
            contentDescription = "Logo",
            modifier = Modifier.align(Alignment.Center)
        )


        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 60.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "SpendWise", style = TextStyle(
                    color = Color.White,
                    fontWeight = FontWeight.W900,
                    fontSize = 30.sp
                )
            )
            Spacer(modifier = Modifier.height(15.dp))

            Text(
                text = "Money in motion connecting you through payment",
                style = TextStyle(
                    color = Color.White,
                    fontWeight = FontWeight.W400,
                    fontSize = 15.sp
                )
            )
        }
    }
}
