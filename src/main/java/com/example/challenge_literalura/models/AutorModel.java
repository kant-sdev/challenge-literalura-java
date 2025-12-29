package com.example.challenge_literalura.models;


import com.example.challenge_literalura.records.AutorRecord;
import jakarta.persistence.*;

@Entity
@Table(name = "autor")
public class AutorModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idAutor;
    private String nomeAutor;
    private Integer anoNascimento;
    private Integer anoFalecimento;

    public AutorModel(){}

    public AutorModel(AutorRecord autor) {
        this.anoNascimento = autor.AnoNascimento();
        this.nomeAutor = autor.NomeAutor();
        this.anoFalecimento = autor.AnoFalecimento();
    }

    public Long getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(Long idAutor) {
        this.idAutor = idAutor;
    }

    public String getNomeAutor() {
        return nomeAutor;
    }

    public void setNomeAutor(String nomeAutor) {
        this.nomeAutor = nomeAutor;
    }

    public Integer getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(Integer anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    public Integer getAnoFalescimento() {
        return anoFalecimento;
    }

    public void setAnoFalescimento(Integer anoFalescimento) {
        this.anoFalecimento = anoFalescimento;
    }

    @Override
    public String toString() {
        return "AutorModel{" +
                "NomeAutor='" + nomeAutor + '\'' +
                ", AnoNascimento=" + anoNascimento +
                ", AnoFalescimento=" + anoFalecimento +
                '}';
    }
}

