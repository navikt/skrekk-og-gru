package no.nav.skrekkoggru.kafka

import no.nav.skrekkoggru.Meldingstjeneste
import org.apache.kafka.clients.admin.AdminClient
import java.util.concurrent.TimeUnit

class Kafka: Meldingstjeneste {
    private val kafkaAdminklient = AdminClient.create(KafkaKonfigurasjon.default.adminConfig())

    override fun isHealthy(): Boolean {
        return try {
            kafkaAdminklient.listTopics()
                .namesToListings()
                .get(3, TimeUnit.SECONDS) != null
        } catch (_: Exception) {
            false
        }
    }

    override fun send(melding: String) {
        TODO("Not yet implemented")
    }
}