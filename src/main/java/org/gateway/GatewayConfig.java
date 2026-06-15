package org.gateway;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class GatewayConfig {

    @Value("${GATEWAY_NOTIFICATIONS_URI:http://localhost:8081}")
    private String notificationsUri;

    @Value("${GATEWAY_TRANSFERS_URI:http://localhost:8080}")
    private String transfersUri;

    @Bean
    public RouteLocator routes(RouteLocatorBuilder builder) {
        return builder.routes()
                .route("notifications", r -> r.path("/api/notifications/**")
                        .uri(notificationsUri))
                .route("transfers", r -> r.path("/api/transfers/**")
                        .uri(transfersUri))
                .build();
    }

}
