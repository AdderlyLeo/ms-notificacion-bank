package org.msvc.infraestructura.events;

import org.msvc.applicacion.NotificacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class NotificacionConsumer {

    private final NotificacionService notificacionService;

    @KafkaListener(topics = "notification-events", groupId = "notifications-service")
    public void consume(String message) {
        // Aquí se parsea el evento y se crea la notificación
        notificacionService.create(
                java.util.UUID.randomUUID(),
                "TRANSFER_COMPLETED",
                message
        );
    }

}
