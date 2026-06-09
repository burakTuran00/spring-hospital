package com.bturan.hospital.utils.common;


import com.bturan.hospital.dto.Auth.AuthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Component
@RequiredArgsConstructor
public class KeycloakUtil {

    private final RestTemplate restTemplate;

    private static final String KEYCLOAK_ADMIN_URL = "http://localhost:8180/admin/realms/hospital";
    private static final String MASTER_TOKEN_URL   = "http://localhost:8180/realms/master/protocol/openid-connect/token";

    public static final String KEYCLOAK_TOKEN_URL = "http://localhost:8180/realms/hospital/protocol/openid-connect/token";
    public static final String CLIENT_ID          = "hospital-client";
    public static final String CLIENT_SECRET      = "BFhQMxYYX53YYQrd19C8esSOHnqj11zY";

    public String getAdminToken() {
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type", "password");
        params.add("client_id",  "admin-cli");
        params.add("username",   "admin");
        params.add("password",   "admin");

        Map body = postForm(MASTER_TOKEN_URL, params);
        return (String) body.get("access_token");
    }

    public void createUser(String adminToken, String username, String email, String firstName, String lastName, String password) {
        Map<String, Object> user = Map.of(
                "username",      username,
                "email",         email,
                "firstName",     firstName,
                "lastName",      lastName,
                "enabled",       true,
                "emailVerified", true,
                "credentials",   new Object[]{
                        Map.of("type", "password", "value", password, "temporary", false)
                }
        );

        ResponseEntity<Void> response = restTemplate.postForEntity(
                KEYCLOAK_ADMIN_URL + "/users",
                new HttpEntity<>(user, jsonBearerHeaders(adminToken)),
                Void.class
        );

        if (response.getStatusCode() != HttpStatus.CREATED) {
            throw new RuntimeException("Kullanıcı oluşturulamadı.");
        }
    }

    @SuppressWarnings("unchecked")
    public String getUserId(String adminToken, String username) {
        ResponseEntity<List> response = restTemplate.exchange(
                KEYCLOAK_ADMIN_URL + "/users?username=" + username,
                HttpMethod.GET,
                new HttpEntity<>(bearerHeaders(adminToken)),
                List.class
        );
        Map<String, Object> user = (Map<String, Object>) response.getBody().get(0);
        return (String) user.get("id");
    }

    @SuppressWarnings("unchecked")
    public void assignRole(String adminToken, String userId, String roleName) {
        ResponseEntity<Map> roleResponse = restTemplate.exchange(
                KEYCLOAK_ADMIN_URL + "/roles/" + roleName,
                HttpMethod.GET,
                new HttpEntity<>(bearerHeaders(adminToken)),
                Map.class
        );

        restTemplate.postForEntity(
                KEYCLOAK_ADMIN_URL + "/users/" + userId + "/role-mappings/realm",
                new HttpEntity<>(new Object[]{ roleResponse.getBody() }, jsonBearerHeaders(adminToken)),
                Void.class
        );
    }

    public AuthResponse toAuthResponse(Map body) {
        return new AuthResponse(
                (String) body.get("access_token"),
                (String) body.get("refresh_token"),
                body.get("expires_in") != null ? Long.valueOf(body.get("expires_in").toString()) : null,
                (String) body.get("token_type")
        );
    }

    public Map postForm(String url, MultiValueMap<String, String> params) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        return restTemplate.postForEntity(url, new HttpEntity<>(params, headers), Map.class).getBody();
    }

    public HttpHeaders bearerHeaders(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        return headers;
    }

    public HttpHeaders jsonBearerHeaders(String token) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(token);
        return headers;
    }
}
