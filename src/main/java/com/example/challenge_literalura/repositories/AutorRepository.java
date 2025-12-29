package com.example.challenge_literalura.repositories;

import com.example.challenge_literalura.models.AutorModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AutorRepository extends JpaRepository<AutorModel, Long> {
    Optional<AutorModel> findByNomeAutor(String NomeAutor);
    @Query("""
        select distinct a
        from AutorModel a
        where a.anoNascimento <= :ano
          and (a.anoFalecimento is null or a.anoFalecimento >= :ano)
    """)
    List<AutorModel> BuscarAutorVivoNoAno(@Param("ano") int ano);
}