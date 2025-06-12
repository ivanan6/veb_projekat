package org.example.projekat.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.projekat.entities.User;

import java.util.List;
@Setter
@Getter
public class PagUser {
    private List<User> users;
    private long ukupno;

    public PagUser() {
    }
}
