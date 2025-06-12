package org.example.projekat.request;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
@Setter
@Getter
public class LoginRequest {
    @NotNull(message = "Username je obavezan")
    @NotEmpty(message = "Username je obavezan")
    private String email;

    @NotNull(message = "Lozinka je obavezna")
    @NotEmpty(message ="Lozinka je obavezna")
    private String lozinka;
}
