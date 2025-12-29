package com.example.challenge_literalura.records;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AutorRecord(
        @JsonAlias("name") String NomeAutor,
        @JsonAlias("birth_year") Integer AnoNascimento,
        @JsonAlias("death_year") Integer AnoFalecimento
) {
}
