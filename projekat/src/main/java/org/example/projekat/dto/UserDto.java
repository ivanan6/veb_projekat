package org.example.projekat.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserDto {
    private int id;
    private String email;
    private String ime;
    private String prezime;
    private boolean aktivan;
    private String tip;


}
