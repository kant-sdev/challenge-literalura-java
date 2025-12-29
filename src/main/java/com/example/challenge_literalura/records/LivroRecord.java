package com.example.challenge_literalura.records;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LivroRecord(
        @JsonAlias("title") String TituloLivro,
        @JsonAlias("authors") List<AutorRecord> Autores,
        @JsonAlias("summaries") List<String> Sinopse,
        @JsonAlias("subjects") List<String> Categorias,
        @JsonAlias("languages") List<String> Idiomas,
        @JsonAlias("download_count") Integer QtdDownloads
) {
}