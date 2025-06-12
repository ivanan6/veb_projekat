package org.example.projekat.entities;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class Tag {
    private int id;
    private String naziv;

    public Tag(int id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }

    public Tag() {
    }
}
