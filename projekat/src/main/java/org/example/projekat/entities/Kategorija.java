package org.example.projekat.entities;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Setter
@Getter
public class Kategorija {
    @NotNull(message = "naziv je obavezan")
    @NotEmpty(message = "naizv je obavezan")
    private String nazivKategorije;
    @NotNull(message = "opis je obavezan")
    @NotEmpty(message = "opis je obavezan")
    private String opis;

    public Kategorija(String nazivKategorije, String opis) {
        this.nazivKategorije = nazivKategorije;
        this.opis = opis;
    }

    public Kategorija() {
    }
}
