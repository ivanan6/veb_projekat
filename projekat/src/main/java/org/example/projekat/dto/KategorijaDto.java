package org.example.projekat.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Setter
@Getter
public class KategorijaDto {

    @NotNull(message = "naziv je obavezan")
    @NotEmpty(message = "naizv je obavezan")
    private String nazivKategorije;
    @NotNull(message = "opis je obavezan")
    @NotEmpty(message = "opis je obavezan")
    private String opis;
    private String originalniOpis;

    public KategorijaDto(String nazivKategorije, String opis, String originalniOpis) {
        this.nazivKategorije = nazivKategorije;
        this.opis = opis;
        this.originalniOpis = originalniOpis;
    }
}