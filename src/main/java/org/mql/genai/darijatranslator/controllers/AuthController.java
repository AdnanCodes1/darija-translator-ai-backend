package org.mql.genai.darijatranslator.controllers;

import org.mql.genai.darijatranslator.models.AuthRequestModel;
import org.mql.genai.darijatranslator.models.AuthResponseModel;
import org.mql.genai.darijatranslator.models.RegisterRequestModel;
import org.mql.genai.darijatranslator.models.ResponseModel;
import org.mql.genai.darijatranslator.services.AuthService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseModel<AuthResponseModel>> login(@RequestBody AuthRequestModel request) {
        try {
            AuthResponseModel response = authService.login(request);
            return ResponseEntity.ok(ResponseModel.success("Login successful", response));
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(ResponseModel.error("Authentication failed: Invalid username or password"));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ResponseModel.error("An error occurred during authentication: " + ex.getMessage()));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<ResponseModel<AuthResponseModel>> register(@RequestBody RegisterRequestModel request) {
        try {
            AuthResponseModel response = authService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ResponseModel.success("User registered successfully", response));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ResponseModel.error(ex.getMessage()));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ResponseModel.error("An error occurred during registration: " + ex.getMessage()));
        }
    }
}
