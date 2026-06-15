package org.msvc.infraestructura.repositorio;

import org.msvc.domain.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface NotificacionRepository extends JpaRepository<Notificacion, UUID> {

    List<Notificacion> findByUserIdOrderByCreatedAtDesc(UUID userId);
}
