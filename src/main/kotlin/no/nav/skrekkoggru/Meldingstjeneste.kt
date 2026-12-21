package no.nav.skrekkoggru

interface Meldingstjeneste {
    fun isHealthy(): Boolean
    fun send(melding: String)
}