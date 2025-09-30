package br.com.mendo.parkin_app.ui.screens.home

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.com.mendo.parkin_app.R
import kotlinx.coroutines.delay

@Composable
fun HomeLoading(
    modifier: Modifier = Modifier,
    showWarning: Boolean = false,
    onRegistrationComplete: () -> Unit
) {
    var loadingState by remember { mutableStateOf(LoadingState.LOADING) }

    val infiniteTransition = rememberInfiniteTransition(label = "rotation")
    val rotationAngle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    LaunchedEffect(Unit) {
        delay(3000)
        loadingState = LoadingState.SUCCESS
        delay(2000)
        onRegistrationComplete()
    }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when (loadingState) {
            LoadingState.LOADING -> {
                Icon(
                    imageVector = Icons.Default.Refresh,
                    contentDescription = "Carregando",
                    modifier = androidx.compose.ui.Modifier
                        .size(64.dp)
                        .rotate(rotationAngle),
                    tint = colorResource(id = R.color.green)
                )

                Spacer(modifier = androidx.compose.ui.Modifier.height(24.dp))

                Text(
                    text = "Registrando...",
                    fontSize = 18.sp,
                    fontFamily = FontFamily(Font(R.font.inter_medium_500)),
                    color = colorResource(id = R.color.text_grey)
                )
            }

            LoadingState.SUCCESS -> {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Registrado",
                    modifier = androidx.compose.ui.Modifier.size(64.dp),
                    tint = colorResource(id = R.color.green)
                )

                Spacer(modifier = androidx.compose.ui.Modifier.height(24.dp))

                Text(
                    text = "Registrado!",
                    fontSize = 18.sp,
                    fontFamily = FontFamily(Font(R.font.inter_medium_500)),
                    color = colorResource(id = R.color.green)
                )
            }
        }
    }
}

enum class LoadingState {
    LOADING,
    SUCCESS
}