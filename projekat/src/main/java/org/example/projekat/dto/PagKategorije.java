package org.example.projekat.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.projekat.entities.Kategorija;

import java.util.List;


@Setter
@Getter
public class PagKategorije {
    private List<Kategorija> kategorije;
    private long ukupno;

    public PagKategorije() {
    }
}
