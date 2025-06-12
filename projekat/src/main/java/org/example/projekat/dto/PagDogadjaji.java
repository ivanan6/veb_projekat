package org.example.projekat.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.projekat.entities.Dogadjaj;
import org.example.projekat.entities.Kategorija;

import java.util.List;
@Setter
@Getter
public class PagDogadjaji {

    private List<DogadjajiDto> dogadjaji;
    private long ukupno;

    public PagDogadjaji() {
    }
}
