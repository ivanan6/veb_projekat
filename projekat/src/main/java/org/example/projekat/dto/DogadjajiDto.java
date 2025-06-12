package org.example.projekat.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class DogadjajiDto {
    private Integer id;
    private String title;
    private LocalDateTime vremeKreiranja;
    private String author;



    public DogadjajiDto() {
    }



}
