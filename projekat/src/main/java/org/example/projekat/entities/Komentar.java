package org.example.projekat.entities;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class Komentar {
    private Integer id;
    @NotNull(message = "Ime je obavezan")
    @NotEmpty(message = "Ime je obavezan")
    private String name;
    @NotNull(message = "Sadrzaj je obavezan")
    @NotEmpty(message = "Sadrzaj je obavezan")
    private String content;
    private Integer dogadjaj_id;
    private int like;
    private int dislike;

    public Komentar(Integer id, String name, String content, Integer dogadjaj_id, int like, int dislike) {
        this.id = id;
        this.name = name;
        this.content = content;
        this.dogadjaj_id = dogadjaj_id;
        this.like = like;
        this.dislike = dislike;
    }

    public Komentar() {
    }
}
