package br.com.mendo.parkin_app.infrastructure.delegate

internal interface MultipleEventsDelegate {
    companion object

    fun processEvent(event: () -> Unit)

    fun processEvent(delay: Long, event: () -> Unit)
}

internal fun MultipleEventsDelegate.Companion.instance(): MultipleEventsDelegate = MultipleEventsDelegateImpl()

private class MultipleEventsDelegateImpl : MultipleEventsDelegate {

    private val now: Long
        get() = System.currentTimeMillis()

    private var lastEventTimeMs: Long = 0

    override fun processEvent(delay: Long, event: () -> Unit) {
        process(delay, event)
    }

    override fun processEvent(event: () -> Unit) {
        process(event = event)
    }

    private fun process(delay: Long = 350L, event: () -> Unit) {
        if (now - lastEventTimeMs >= delay) {
            event.invoke()
        }

        lastEventTimeMs = now
    }
}