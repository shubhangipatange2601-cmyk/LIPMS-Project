package com.lipms.lipms.iam.integration.keycloak;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.KeycloakBuilder;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Component;

import jakarta.ws.rs.core.Response;

@Component
public class KeycloakAdminClient {

    private final KeycloakProperties keycloakProperties;

    public KeycloakAdminClient(KeycloakProperties keycloakProperties) {
        this.keycloakProperties = keycloakProperties;
    }

    public Response createUser(
            String accessToken,
            UserRepresentation userRepresentation) {

        try (Keycloak keycloak = KeycloakBuilder.builder()
                .serverUrl(keycloakProperties.getServerUrl())
                .realm(keycloakProperties.getRealm())
                .authorization("Bearer " + accessToken)
                .build()) {

            return keycloak
                    .realm(keycloakProperties.getRealm())
                    .users()
                    .create(userRepresentation);
        }
    }
}
