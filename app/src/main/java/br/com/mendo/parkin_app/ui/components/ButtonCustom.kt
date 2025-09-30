package br.com.mendo.parkin_app.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.mendo.parkin_app.R
import br.com.mendo.parkin_app.infrastructure.extensions.rememberSafeClick
import br.com.mendo.parkin_app.ui.theme.TextStyles

@Preview
@Composable
fun ButtonCustomPreview() {
    ButtonCustom(text = "Button Action")
}

@Composable
fun ButtonCustom(
    text: String,
    modifier: Modifier = Modifier,
    textModifier: Modifier? = null,
    shape: RoundedCornerShape = RoundedCornerShape(8.dp),
    background: Color = colorResource(R.color.teal_700),
    backgroundLoading: Color = colorResource(R.color.teal_200),
    border: BorderStroke? = null,
    textStyles: TextStyle = TextStyles.ButtonDefault,
    onClick: () -> Unit = {},
    loading: Boolean = false,
    loadingColor: Color = Color.White,
    content: @Composable RowScope.() -> Unit = {
        Text(
            modifier = textModifier ?: Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            text = text,
            style = textStyles
        )
    }
) {
    val buttonBgColor = if (loading) {
        backgroundLoading
    } else {
        background
    }

    Button(
        modifier = modifier,
        shape = shape,
        colors = ButtonDefaults.buttonColors(containerColor = buttonBgColor),
        border = border,
        content = {
            Row(
                modifier = Modifier.padding(horizontal = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(Modifier.size(20.dp))

                Row(
                    modifier = Modifier.weight(1f, fill = false)
                ) {
                    content()
                }

                if (loading) {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .padding(start = 4.dp)
                            .size(16.dp)
                            .align(Alignment.CenterVertically),
                        color = loadingColor,
                        strokeWidth = 2.dp
                    )
                } else {
                    Spacer(Modifier.size(20.dp))
                }
            }
        },
        onClick = rememberSafeClick {
            if (!loading) {
                onClick()
            }
        }
    )
}