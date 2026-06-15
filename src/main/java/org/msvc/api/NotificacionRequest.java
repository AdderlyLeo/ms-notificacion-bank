package org.msvc.api;

import java.util.UUID;

public record NotificacionRequest(
        UUID userId,
        String type,
        String payload
) {}
