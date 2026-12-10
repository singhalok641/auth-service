#!/usr/bin/env python3
# Adds the Kafka starter to pom.xml and the Kafka lines to application.properties. Run it from the user service folder:
#   bash given/apply.sh kafka
# It does nothing if they are already there.
import pathlib
pom = pathlib.Path("pom.xml"); text = pom.read_text()
if "spring-boot-starter-kafka" not in text:
    block = """        <!-- Kafka: send events -->
        <dependency>
            <groupId>org.springframework.boot</groupId>
            <artifactId>spring-boot-starter-kafka</artifactId>
        </dependency>
"""
    pom.write_text(text.replace("    </dependencies>", block + "    </dependencies>", 1))
props = pathlib.Path("src/main/resources/application.properties"); ptext = props.read_text()
if "spring.kafka.bootstrap-servers" not in ptext:
    props.write_text(ptext.rstrip("\n") + """

# Kafka. The broker runs on this laptop. Keys are text, values are JSON.
spring.kafka.bootstrap-servers=localhost:9092
spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.producer.value-serializer=org.springframework.kafka.support.serializer.JacksonJsonSerializer
# Do not put our Java class name in the message. Readers have their own class.
spring.kafka.producer.properties.spring.json.add.type.headers=false
# If Kafka does not answer, give up after 3 seconds. A web request must not wait a minute.
spring.kafka.producer.properties.max.block.ms=3000
""")
