package br.com.mendo.parkin_app.ui.theme

import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp
import br.com.mendo.parkin_app.R

object TextStyles {
    @Composable
    fun medium(fontSize: TextUnit, color: Color = Color.Black) = TextStyle(
        fontSize = fontSize,
        color = color,
        fontFamily = FontFamily(Font(R.font.inter_medium_500))
    )

    val ButtonDefault
        @Composable get() = medium(16.sp, colorResource(R.color.white))
}