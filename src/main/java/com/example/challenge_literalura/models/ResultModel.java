package com.example.challenge_literalura.models;


import java.util.List;

public class ResultModel {
    private List<LivroModel> Livro;

    public ResultModel(){
    }

    public ResultModel(List<LivroModel> resultado){
        this.Livro = resultado;
    }

    public List<LivroModel> getLivro() {
        return Livro;
    }

    public void setLivro(List<LivroModel> livro) {
        Livro = livro;
    }

    @Override
    public String toString() {
        return "ResultModel{" +
                "Livro=" + Livro +
                '}';
    }

    public String ExibirInformacoes() {
        if(Livro == null || Livro.isEmpty()){
            return "Nenhum Livro Encontrado";
        }
        return Livro.stream().map(LivroModel::ExibirInformacoesLivro).reduce("", String::concat);
    }
}