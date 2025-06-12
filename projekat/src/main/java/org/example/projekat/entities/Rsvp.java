package org.example.projekat.entities;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
@Getter
@Setter
public class Rsvp {
    private int id;
    private String email;
    private int dogadjajId;
    private LocalDate datumPrijave;

    public Rsvp() {
    }
}
