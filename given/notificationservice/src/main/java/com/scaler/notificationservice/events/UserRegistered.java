package com.scaler.notificationservice.events;

import java.time.Instant;

// Our own copy of the event. The two services share no Java code, only the shape of the JSON.
public record UserRegistered(String eventId, Instant occurredAt, Long userId, String email) {
}
