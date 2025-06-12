package org.example.projekat.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
@Getter
@Setter
public class DogadjajiZaKategorijuDto {
    private Integer id;
    private String title;
    private String content;
    private LocalDateTime vremeKreiranja;

}
