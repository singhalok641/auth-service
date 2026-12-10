# given/ for the Kafka class

Copy this folder into your user service folder, next to `pom.xml`. Never run `apply.sh` inside the cloned class repository itself.

| What | Use |
|---|---|
| `apply.sh` | `bash given/apply.sh kafka`. Run it in the user service folder (the one with `pom.xml`). It adds the Kafka starter to `pom.xml`, the Kafka lines to `application.properties`, and `config/KafkaConfig.java` (makes the topic `user.registered` with 3 partitions at start). Running it twice changes nothing. |
| `kafka.py`, `KafkaConfig.java` | Used by `apply.sh kafka`. |
| `notificationservice/` | The notification app, ready except for the parts typed in class. From the folder that holds your user service: `cp -r userauthservice/given/notificationservice notificationservice`. It has the Kafka, Jackson, mail and Redis starters, the main class, its own copy of `UserRegistered`, the properties, and `KafkaPlumbingConfig` (a bookmark on every partition at start, the dead-letter topic with 3 partitions, and sending raw bytes to it). No web part and no database. |
| `typed/` | Every piece typed in class, in order. Use one when you are behind. |

The pieces in `typed/`:

| File | Where it goes |
|---|---|
| `01-user-registered.txt` | user service, `events/UserRegistered.java` |
| `03-user-event-publisher.txt` | user service, `services/UserEventPublisher.java` |
| `04-auth-service.txt` | user service, two changes in `services/AuthService.java` |
| `05-welcome-email-listener.txt` | notification app, `listeners/WelcomeEmailListener.java` (the first version) |
| `06-error-properties.txt` | notification app, `application.properties` (the bad-message step) |
| `07-kafka-error-config.txt` | notification app, `config/KafkaErrorConfig.java` |
| `08-welcome-email-listener-with-redis.txt` | notification app, `listeners/WelcomeEmailListener.java` (the final version, with the Redis check) |

What you need running: Kafka 4.4.0 on port 9092, Mailpit (SMTP on 1025, inbox on http://localhost:8025), Redis on 6379, and MySQL for the user service.
