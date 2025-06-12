package org.example.projekat.greske;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ErrorResponseDto {
    private List<String> greske;

    public ErrorResponseDto() {}

    public ErrorResponseDto(List<String> greske) {
        this.greske = greske;
    }
}

