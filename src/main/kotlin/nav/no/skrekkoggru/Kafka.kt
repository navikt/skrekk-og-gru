package nav.no.skrekkoggru

import org.apache.kafka.clients.admin.AdminClient
import java.util.concurrent.TimeUnit

val kafkaAdminklient = AdminClient.create(KafkaKonfigurasjon.default.adminConfig())

class Kafka {
    fun isHealthy(): Boolean {
        return try {
            kafkaAdminklient.listTopics()
                .namesToListings()
                .get(3, TimeUnit.SECONDS) != null
        } catch (_: Exception) {
            false
        }
    }
}