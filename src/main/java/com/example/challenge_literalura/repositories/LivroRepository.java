package com.example.challenge_literalura.repositories;

import com.example.challenge_literalura.models.LivroModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LivroRepository extends JpaRepository<LivroModel, Long> {
    boolean existsByTituloLivro(String TituloLivro);

    @Query("""
        SELECT DISTINCT l
        FROM LivroModel l
        JOIN l.idiomas i
        WHERE LOWER(i) = LOWER(:idioma)
    """)
    List<LivroModel> findByIdioma(String idioma);
}