package com.example.kavyakanaja.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import com.example.kavyakanaja.R
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onNavigateToHome: () -> Unit
) {

    val alpha = remember {
        Animatable(0f)
    }

    LaunchedEffect(true) {

        alpha.animateTo(
            targetValue = 1f,
            animationSpec = tween(1500)
        )

        delay(2000)

        onNavigateToHome()
    }

    Box(
        modifier = Modifier
            .fillMaxSize(),

        contentAlignment =
            Alignment.Center
    ) {

        Column(
            horizontalAlignment =
                Alignment.CenterHorizontally
        ) {

            Image(
                painter = painterResource(
                    id = R.drawable.kavya_logo
                ),

                contentDescription = "Logo",

                modifier = Modifier
                    .size(140.dp)
                    .alpha(alpha.value),

                contentScale =
                    ContentScale.Fit
            )

            Spacer(
                modifier =
                    Modifier.height(20.dp)
            )

            Text(
                text = "Kavya-Kanaja",

                style =
                    MaterialTheme.typography.displaySmall,

                fontWeight =
                    FontWeight.Bold,

                letterSpacing = (-1).sp,

                modifier =
                    Modifier.alpha(alpha.value)
            )
        }
    }
}