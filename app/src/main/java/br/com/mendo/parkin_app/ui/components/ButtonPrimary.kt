package br.com.mendo.parkin_app.ui.components

import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import br.com.mendo.parkin_app.ui.theme.TextStyles

@Preview
@Composable
fun ButtonPrimaryPreview() {
    ButtonPrimary(text = "Button Primary")
}

@Composable
fun ButtonPrimary(
    text: String,
    modifier: Modifier = Modifier,
    contentModifier: Modifier = Modifier,
    loading: Boolean = false,
    onClick: () -> Unit = {},
    content: @Composable RowScope.() -> Unit = {
        Text(
            modifier = contentModifier.padding(horizontal = 12.dp, vertical = 8.dp),
            text = text,
            style = TextStyles.ButtonDefault,
            textAlign = TextAlign.Center
        )
    }
) {
    ButtonCustom(
        modifier = modifier,
        text = text,
        loading = loading,
        onClick = onClick,
        content = content
    )
}