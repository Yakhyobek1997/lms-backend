package com.example.lms.dto;
import jakarta.validation.constraints.*;

public class AuthDtos {
    public static class SignupRequest {
        @Email @NotBlank public String email;
        @NotBlank @Size(min=6) public String password;
        @NotBlank public String fullName;
    }
    public static class LoginRequest {
        @Email @NotBlank public String email;
        @NotBlank public String password;
    }
    public static class TokenResponse {
        public String accessToken;
        public TokenResponse(String t){this.accessToken=t;}
    }
}
