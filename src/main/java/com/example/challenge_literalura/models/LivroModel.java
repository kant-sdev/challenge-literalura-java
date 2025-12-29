package com.example.challenge_literalura.models;

import com.example.challenge_literalura.records.LivroRecord;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "livros")
public class LivroModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idLivro;
    @Column(columnDefinition = "TEXT")
    private String tituloLivro;
    @ManyToMany
    @JoinTable(
            name = "livro_autor",
            joinColumns = @JoinColumn(name = "livro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<AutorModel> autores;
    @ElementCollection
    @CollectionTable(
            name = "livro_sinopse",
            joinColumns = @JoinColumn(name = "livro_id")
    )
    @Column(columnDefinition = "TEXT")
    private List<String> sinopse;
    @ElementCollection
    @CollectionTable(
            name = "livro_categoria",
            joinColumns = @JoinColumn(name = "livro_id")
    )
    @Column(length = 255)
    private List<String> categorias;
    @ElementCollection
    @CollectionTable(
            name = "livro_idioma",
            joinColumns = @JoinColumn(name = "livro_id")
    )
    @Column(length = 10)
    private List<String> idiomas;
    private Integer qtdDownloads;

    public LivroModel(){

    }

    public LivroModel(LivroRecord livro){
        this.tituloLivro = livro.TituloLivro();;
        this.autores = livro.Autores().stream().map(AutorModel::new).toList();
        this.sinopse = livro.Sinopse();
        this.categorias = livro.Categorias();
        this.idiomas = livro.Idiomas();
        this.qtdDownloads = livro.QtdDownloads();
    }

    public Integer getQtdDownloads() {
        return qtdDownloads;
    }

    public void setQtdDownloads(Integer qtdDownloads) {
        this.qtdDownloads = qtdDownloads;
    }

    public List<String> getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(List<String> idiomas) {
        this.idiomas = idiomas;
    }

    public List<String> getCategorias() {
        return categorias;
    }

    public void setCategorias(List<String> categorias) {
        this.categorias = categorias;
    }

    public List<String> getSinopse() {
        return sinopse;
    }

    public void setSinopse(List<String> sinopse) {
        this.sinopse = sinopse;
    }

    public List<AutorModel> getAutores() {
        return autores;
    }

    public void setAutores(List<AutorModel> autores) {
        this.autores = autores;
    }

    public String getTituloLivro() {
        return tituloLivro;
    }

    public void setTituloLivro(String tituloLivro) {
        this.tituloLivro = tituloLivro;
    }

    public Long getIdLivro() {
        return idLivro;
    }

    public void setIdLivro(Long idLivro) {
        this.idLivro = idLivro;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "titulo='" + tituloLivro + '\'' +
                ", downloads=" + qtdDownloads +
                '}';
    }

    public String ExibirInformacoesLivro(){
        String autorLivro = autores == null || autores.isEmpty()
                ? "Autor(es) não encontrado "
                : autores.stream().map(AutorModel::getNomeAutor).reduce((a, b) -> a + "," + b).orElse("Não Informado");

        String categoriasLivro = categorias == null || categorias.isEmpty()
                ? "Sem categorias para o livro"
                : String.join(", ", categorias);

        String idiomasLivro = idiomas == null || idiomas.isEmpty()
                ? "Sem outros idiomas"
                : String.join(", ", idiomas);

        return """
        ----------------------------------------
        Título       : %s
        Autor(es)    : %s
        Idioma(s)    : %s
        Categorias   : %s
        Downloads    : %d
        
        Sinopse:
        %s
        ----------------------------------------
        """.formatted(
                tituloLivro,
                autorLivro,
                idiomasLivro,
                categorias,
                qtdDownloads,
                sinopse != null && !sinopse.isEmpty() ? sinopse.get(0) : "Não disponível"
        );
    }
}