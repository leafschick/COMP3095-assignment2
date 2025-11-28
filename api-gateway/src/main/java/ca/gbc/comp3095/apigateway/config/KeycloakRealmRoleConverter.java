package ca.gbc.comp3095.apigateway.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.*;
import java.util.stream.Collectors;


public final class KeycloakRealmRoleConverter
        implements Converter<Jwt, Collection<GrantedAuthority>> {

    @Override
    @SuppressWarnings("unchecked")
    public Collection<GrantedAuthority> convert(Jwt jwt) {

        Set<String> roles = new HashSet<>();

        // 1) Realm roles: realm_access.roles
        Map<String, Object> realmAccess = jwt.getClaim("realm_access");
        if (realmAccess != null) {
            Object realmRoles = realmAccess.get("roles");
            if (realmRoles instanceof Collection<?> cr) {
                cr.forEach(r -> roles.add(String.valueOf(r)));
            }
        }


        Map<String, Object> resourceAccess = jwt.getClaim("resource_access");
        if (resourceAccess != null) {
            for (Object clientVal : resourceAccess.values()) {
                if (clientVal instanceof Map<?, ?> clientMap) {
                    Object clientRoles = clientMap.get("roles");
                    if (clientRoles instanceof Collection<?> cr) {
                        cr.forEach(r -> roles.add(String.valueOf(r)));
                    }
                }
            }
        }

        return roles.stream()
                .filter(Objects::nonNull)
                .map(String::valueOf)
                .map(roleName ->
                        roleName.startsWith("ROLE_") ? roleName : "ROLE_" + roleName
                )
                .map(SimpleGrantedAuthority::new)
                .collect(Collectors.toSet());
    }
}
