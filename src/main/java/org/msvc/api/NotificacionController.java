package org.msvc.api;

import lombok.RequiredArgsConstructor;
import org.msvc.applicacion.NotificacionService;
import org.msvc.domain.Notificacion;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificacionController {

    private final NotificacionService notificationService;

    @PostMapping
    public ResponseEntity<Void> create(@RequestBody NotificacionRequest request) {
        notificationService.create(request.userId(), request.type(), request.payload());
        return ResponseEntity.accepted().build();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Notificacion>> getByUser(@PathVariable UUID userId) {
        return ResponseEntity.ok(notificationService.getByUser(userId));
    }
}