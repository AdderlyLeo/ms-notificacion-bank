package org.msvc.applicacion;


import lombok.RequiredArgsConstructor;
import org.msvc.domain.Notificacion;
import org.msvc.infraestructura.repositorio.NotificacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class NotificacionService {

    private final NotificacionRepository repository;

    public void create(UUID userId, String type, String payload) {
        Notificacion notification = Notificacion.builder()
                .userId(userId)
                .type(type)
                .payload(payload)
                .build();

        repository.save(notification);
    }

    public List<Notificacion> getByUser(UUID userId) {
        return repository.findByUserIdOrderByCreatedAtDesc(userId);
    }

}
