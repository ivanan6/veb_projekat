package org.example.projekat.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class PagDogadjajiZaKategoriju {
    private List<DogadjajiZaKategorijuDto> dogadjaji ;
    private long ukupno;

    public PagDogadjajiZaKategoriju() {
    }
}
