package com.scaler.notificationservice.config;

import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.serialization.ByteArraySerializer;
import org.apache.kafka.common.serialization.Serializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.boot.kafka.autoconfigure.KafkaProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ContainerCustomizer;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.ProducerFactory;
import org.springframework.kafka.listener.ConcurrentMessageListenerContainer;
import org.springframework.kafka.listener.ContainerProperties.AssignmentCommitOption;
import org.springframework.kafka.support.serializer.DelegatingByTypeSerializer;
import org.springframework.kafka.support.serializer.JacksonJsonSerializer;

// Plumbing. Nothing here is typed in class.
@Configuration
public class KafkaPlumbingConfig {

    // Used by the dead-letter step (the second break). The dead-letter topic is a normal topic. Same 3 partitions, so a failed message keeps its partition number.
    @Bean
    public NewTopic deadLetterTopic() {
        return TopicBuilder.name("user.registered-dlt").partitions(3).replicas(1).build();
    }

    // When the app gets its partitions, it saves a bookmark on each one at once, even on a partition
    // that has no message yet. Then the lag table always lists every partition.
    @Bean
    public ContainerCustomizer<Object, Object, ConcurrentMessageListenerContainer<Object, Object>> bookmarkEveryPartition() {
        return container -> container.getContainerProperties()
                .setAssignmentCommitOption(AssignmentCommitOption.ALWAYS);
    }

    // Used by the dead-letter step (the second break). This app sends only one kind of message:
    // a failed one, to the dead-letter topic. A message that could not be read is sent as its
    // original raw bytes. Any other failed message is sent as JSON.
    // Object, Object is the type that Spring Boot's KafkaTemplate asks for.
    @Bean
    @SuppressWarnings({"unchecked", "rawtypes"})
    public ProducerFactory<Object, Object> producerFactory(KafkaProperties properties) {
        Map<Class<?>, Serializer<?>> byType = new LinkedHashMap<>();
        byType.put(byte[].class, new ByteArraySerializer());
        byType.put(Object.class, new JacksonJsonSerializer<>());
        return new DefaultKafkaProducerFactory(properties.buildProducerProperties(),
                new StringSerializer(), new DelegatingByTypeSerializer(byType, true));
    }
}
