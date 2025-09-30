package br.com.mendo.parkin_app.infrastructure.extensions

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import br.com.mendo.parkin_app.infrastructure.delegate.MultipleEventsDelegate
import br.com.mendo.parkin_app.infrastructure.delegate.instance

@Composable
fun rememberSafeClick(
    delay: Long = 500L,
    onClick: () -> Unit
): () -> Unit {
    val multipleEventsCutter = remember { MultipleEventsDelegate.instance() }

    return {
        multipleEventsCutter.processEvent(delay, onClick)
    }
}