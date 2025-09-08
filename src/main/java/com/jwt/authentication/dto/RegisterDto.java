package com.jwt.authentication.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor@NoArgsConstructor
public class RegisterDto {

    @NotBlank@NotBlank
    private String fullName;
    @NotBlank@NotBlank
    private String username;
    @NotBlank@NotBlank@Email
    private String email;
    @NotBlank@NotBlank
    private String password;
}
