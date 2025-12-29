package com.example.challenge_literalura.records;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ResultRecord(
        @JsonAlias("results")List<LivroRecord> Livro
) {
}
