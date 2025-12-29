package com.example.challenge_literalura.services;

import com.example.challenge_literalura.client.ClientApi;
import com.example.challenge_literalura.models.LivroModel;
import com.example.challenge_literalura.models.ResultModel;
import com.example.challenge_literalura.records.ResultRecord;
import com.example.challenge_literalura.repositories.AutorRepository;
import com.example.challenge_literalura.repositories.LivroRepository;
import com.example.challenge_literalura.utils.FormataDadosApi;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivroService {

    private final String API_URL = "https://gutendex.com/books/";
    private final ClientApi consumoApi;
    private final FormataDadosApi formataDadosApi;
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;

    public LivroService(
            ClientApi consumoApi,
            FormataDadosApi formataDadosApi,
            LivroRepository livroRepository,
            AutorRepository autorRepository
    ){
        this.consumoApi = consumoApi;
        this.formataDadosApi = formataDadosApi;
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
    }

    public ResultModel BuscarLivro(){
        var json = consumoApi.BuscaDadosApi(API_URL);
        ResultRecord resultado = formataDadosApi.FormataDadosApi(json, ResultRecord.class);

        List<LivroModel> livros = resultado.Livro().stream()
                .map(LivroModel::new)
                .toList();

        return new ResultModel(livros);
    }

    @Transactional
    public ResultModel BuscarLivroPorTitulo(String nomeLivro){
        var json = consumoApi.BuscaDadosApi(API_URL + "?search=" + nomeLivro.replace(" ", "+"));
        ResultRecord resultado = formataDadosApi.FormataDadosApi(json, ResultRecord.class);
        var livroOptional = resultado.Livro().stream()
                .findFirst();

        if (livroOptional.isEmpty()) {
            return new ResultModel(List.of());
        }

        LivroModel livro = new LivroModel(livroOptional.get());

        if (!livroRepository.existsByTituloLivro(livro.getTituloLivro())) {

            var autores = livro.getAutores().stream()
                    .map(a ->
                            autorRepository.findByNomeAutor(a.getNomeAutor())
                                    .orElseGet(() -> autorRepository.save(a))
                    )
                    .toList();

            livro.setAutores(autores);
            livroRepository.save(livro);
        }

        return new ResultModel(List.of(livro));
    }

    public List<LivroModel> ListarLivrosSalvos(){
        return livroRepository.findAll();
    }

    public List<LivroModel> ListarLivroPorIdioma(String idioma){
        return livroRepository.findByIdioma(idioma);
    }
}