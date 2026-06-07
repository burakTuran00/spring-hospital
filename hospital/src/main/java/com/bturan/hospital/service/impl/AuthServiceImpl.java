package com.bturan.hospital.service.impl;


import com.bturan.hospital.dto.Auth.AuthResponse;
import com.bturan.hospital.dto.Auth.LoginRequest;
import com.bturan.hospital.dto.Auth.RefreshTokenRequest;
import com.bturan.hospital.dto.Auth.RegisterRequest;
import com.bturan.hospital.exception.custom.BusinessException;
import com.bturan.hospital.service.interfaces.AuthService;
import com.bturan.hospital.utils.KeycloakUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;

import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final KeycloakUtil keycloakUtil;

    private static final String KEYCLOAK_TOKEN_URL = "http://localhost:8180/realms/hospital/protocol/openid-connect/token";
    private static final String CLIENT_ID          = "hospital-client";
    private static final String CLIENT_SECRET      = "5b7UofON1cMC2YYesFP8RPolTVX8n0V6";

    @Override
    public AuthResponse login(LoginRequest request) {
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type",    "password");
        params.add("client_id",     CLIENT_ID);
        params.add("client_secret", CLIENT_SECRET);
        params.add("username",      request.username());
        params.add("password",      request.password());

        try {
            Map body = keycloakUtil.postForm(KEYCLOAK_TOKEN_URL, params);
            return keycloakUtil.toAuthResponse(body);
        } catch (Exception e) {
            throw new BusinessException("Kullanıcı adı veya şifre hatalı.", HttpStatus.UNAUTHORIZED);
        }
    }

    @Override
    public AuthResponse refresh(RefreshTokenRequest request) {
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();
        params.add("grant_type",    "refresh_token");
        params.add("client_id",     CLIENT_ID);
        params.add("client_secret", CLIENT_SECRET);
        params.add("refresh_token", request.refreshToken());

        try {
            Map body = keycloakUtil.postForm(KEYCLOAK_TOKEN_URL, params);
            return keycloakUtil.toAuthResponse(body);
        } catch (Exception e) {
            throw new BusinessException("Token yenilenemedi.", HttpStatus.UNAUTHORIZED);
        }
    }

    @Override
    public void register(RegisterRequest request) {
        try {
            String adminToken = keycloakUtil.getAdminToken();
            keycloakUtil.createUser(adminToken, request.username(), request.email(),
                    request.firstName(), request.lastName(), request.password());
            String userId = keycloakUtil.getUserId(adminToken, request.username());
            keycloakUtil.assignRole(adminToken, userId, request.role());
            log.info("Kullanıcı oluşturuldu: {}", request.username());
        } catch (BusinessException e) {
            throw e;
        } catch (Exception e) {
            throw new BusinessException(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}

