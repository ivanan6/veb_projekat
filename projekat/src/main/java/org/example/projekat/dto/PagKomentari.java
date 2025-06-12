package org.example.projekat.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.projekat.entities.Komentar;

import java.util.List;
@Getter
@Setter
public class PagKomentari {
    private List<Komentar> komentari;
    private long ukupno;

    public PagKomentari() {
    }
}
