package org.example.projekat.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class DogadjajNajnovijiDto {
    private Integer id;
    private String title;
    private LocalDateTime vremeKreiranja;
    private String kategorija;

    public DogadjajNajnovijiDto() {
    }
}
