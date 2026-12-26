package com.lipms.lipms.security.converter;
import com.lipms.lipms.iam.enums.UserRole;
import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

    @Component
    public class KeycloakJwtAuthenticationConverter
            implements Converter<Jwt, AbstractAuthenticationToken> {

        @Override
        public AbstractAuthenticationToken convert(Jwt jwt) {

            Set<GrantedAuthority> authorities = new HashSet<>();

            // Extract realm_access from Keycloak JWT
            Object realmAccess = jwt.getClaims().get("realm_access");

            if (realmAccess instanceof Map<?, ?> realmAccessMap) {

                // Extract roles from realm_access
                Object rolesObject = realmAccessMap.get("roles");

                if (rolesObject instanceof Collection<?> roles) {

                    for (Object role : roles) {

                        if (role instanceof String roleName) {

                            try {

                                // Validate role using UserRole enum
                                UserRole.valueOf(roleName);

                                // Convert Keycloak role into Spring authority
                                authorities.add(
                                        new SimpleGrantedAuthority(
                                                "ROLE_" + roleName
                                        )
                                );

                            } catch (IllegalArgumentException exception) {

                                // Ignore unrecognized application roles
                            }
                        }
                    }
                }
            }

            // Extract username from JWT
            String principalName = jwt.getClaimAsString(
                    "preferred_username"
            );

            if (principalName == null || principalName.isBlank()) {
                principalName = jwt.getSubject();
            }

            // Return authenticated user with authorities
            return new JwtAuthenticationToken(
                    jwt,
                    authorities,
                    principalName
            );
        }
    }


