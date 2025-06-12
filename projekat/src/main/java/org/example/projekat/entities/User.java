package org.example.projekat.entities;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class User {
    private int id;
    @NotNull(message = "email je obavezan")
    @NotEmpty(message = "email je obavezan")
    @Email
    private String email;
    @NotNull(message = "Ime je obavezan")
    @NotEmpty(message = "Ime je obavezan")
    private String ime;
    @NotNull(message = "Prezime je obavezan")
    @NotEmpty(message = "Prezime je obavezan")
    private String prezime;
    private String role;
    private Boolean status;
    @NotNull(message = "sifra je obavezan")
    @NotEmpty(message = "sifra je obavezan")
    private String sifra;

    public User() {
    }

    public User(int id, String email, String ime, String prezime, String role, Boolean status) {
        this.id = id;
        this.email = email;
        this.ime = ime;
        this.prezime = prezime;
        this.role = role;
        this.status = status;
    }

    public User(int id, String email, String ime, String prezime, String role, Boolean status, String sifra) {
        this.id = id;
        this.email = email;
        this.ime = ime;
        this.prezime = prezime;
        this.role = role;
        this.status = status;
        this.sifra = sifra;
    }

    public User(String email, String ime, String prezime, String role, Boolean status, String sifra) {
        this.email = email;
        this.ime = ime;
        this.prezime = prezime;
        this.role = role;
        this.status = status;
        this.sifra = sifra;
    }
}
