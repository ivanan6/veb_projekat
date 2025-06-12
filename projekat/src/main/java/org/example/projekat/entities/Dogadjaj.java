package org.example.projekat.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class Dogadjaj {
    private Integer id;

    @NotNull(message = "Naslov je obavezan")
    @NotEmpty(message = "Naslov je obavezan")
    private String title;
    @NotNull(message = "Sadrzaj je obavezan")
    @NotEmpty(message = "Sadrzaj je obavezan")
    private String content;

    private LocalDateTime vremeKreiranja;
    @NotNull(message = "datum je obavezan")
    private LocalDateTime datumOdrzavanja;
    @NotNull(message = "lokacija je obavezan")
    @NotEmpty(message = "lokacija je obavezan")
    private String lokacija;

    private int brojPosetioca =0;
    private String author;
    @NotNull(message = "kategorija je obavezan")
    @NotEmpty(message = "kategorija je obavezan")
    private String kategorija;
    private List<String> tagoviLista;
    @NotNull(message = "tagoviTekst je obavezan")
    @NotEmpty(message = "tagoviTekst je obavezan")
    private String tagoviTekst;


    private Integer maxKapacitet;
    private Integer likeCount;
    private Integer dislikeCount;
    //private List<Komentar> komentarList = new CopyOnWriteArrayList<>();
//    @JsonIgnore
//    private final Object LOCK = new Object();
//


    public Dogadjaj() {
    }

    public Dogadjaj(Integer id, String title, String author, LocalDateTime vremeKreiranja) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.vremeKreiranja = vremeKreiranja;
    }

    public Dogadjaj(Integer id, String title, String content, LocalDateTime datumOdrzavanja, String lokacija, String kategorija, Integer maxKapacitet,String author, Integer like, Integer dislikeCount, Integer brojPosetioca) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.datumOdrzavanja = datumOdrzavanja;
        this.lokacija = lokacija;
        this.kategorija = kategorija;
        this.maxKapacitet = maxKapacitet;
        this.author = author;
        this.likeCount = like;
        this.dislikeCount = dislikeCount;
        this.brojPosetioca = brojPosetioca;
    }

    public Dogadjaj(Integer id, String title, String content, LocalDateTime datumOdrzavanja, String lokacija, String kategorija, String author,Integer like, Integer dislikeCount,Integer brojPosetioca) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.datumOdrzavanja = datumOdrzavanja;
        this.lokacija = lokacija;
        this.kategorija = kategorija;
        this.author = author;
        this.likeCount = like;
        this.dislikeCount = dislikeCount;
        this.brojPosetioca = brojPosetioca;

    }

    public Dogadjaj(Integer id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }

    public Dogadjaj(Integer id, String title, LocalDateTime vremeKreiranja, String kategorija) {
        this.id = id;
        this.title = title;
        this.vremeKreiranja = vremeKreiranja;
        this.kategorija = kategorija;
    }



    //
//    @JsonIgnore
//    public Object getLOCK() {
//        return LOCK;
//    }


}
