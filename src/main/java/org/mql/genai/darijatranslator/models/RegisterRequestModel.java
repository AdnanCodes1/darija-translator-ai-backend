package org.mql.genai.darijatranslator.models;

public class RegisterRequestModel {

    private String username;
    private String password;
    private String role = "USER";

    public RegisterRequestModel() {
    }

    public RegisterRequestModel(String username, String password, String role) {
        this.username = username;
        this.password = password;
        this.role = (role == null || role.isBlank()) ? "USER" : role;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
