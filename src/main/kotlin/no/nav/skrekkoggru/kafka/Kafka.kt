package no.nav.skrekkoggru.kafka

import no.nav.skrekkoggru.Meldingstjeneste
import org.apache.kafka.clients.admin.AdminClient
import org.apache.kafka.clients.producer.KafkaProducer
import org.apache.kafka.clients.producer.ProducerRecord
import java.util.concurrent.TimeUnit

class Kafka: Meldingstjeneste {
    private val admin = AdminClient.create(KafkaKonfigurasjon.default.adminConfig())
    private val producer = KafkaProducer<String, String>(KafkaKonfigurasjon.default.producerConfig())

    override fun isHealthy(): Boolean {
        return try {
            admin.listTopics()
                .namesToListings()
                .get(3, TimeUnit.SECONDS) != null
        } catch (_: Exception) {
            false
        }
    }

    override fun send(melding: String) {
        producer.send(ProducerRecord("skatt-og-trekk.skatt-og-trekk", melding)).get()
    }
}