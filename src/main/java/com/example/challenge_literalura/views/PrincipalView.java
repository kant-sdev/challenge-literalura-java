package com.example.challenge_literalura.views;


import com.example.challenge_literalura.services.AutorService;
import com.example.challenge_literalura.services.LivroService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class PrincipalView {

    private final Scanner scanner = new Scanner(System.in);
    private final LivroService livroService;
    private final AutorService autorService;

    private final String MenuPrincipal = """
            ========================================
                    DESAFIO LITERALURA
            ========================================
            
            [1] Buscar Livro(s).
            [2] Listar Livro(s).
            [3] Listar Livro por Idioma(s).
            [4] Listar Autor(es).
            [5] Listar Autores Vivos em um Ano.
            
            [0] Sair
            """;

    public PrincipalView(LivroService livroService, AutorService autorService){
        this.livroService = livroService;
        this.autorService = autorService;
    }

    public void run (){
        int option = -1;

        while (option != 0 ){
            System.out.println(MenuPrincipal);
            System.out.printf("\n Escolha uma opção: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option){
                case 1 -> BuscarLivro();
                case 2 -> ListarLivro();
                case 3 -> ListarLivroPorIdioma();
                case 4 -> ListarAutores();
                case 5 -> ListarAutoreVidosEmUmAno();
                case 0 -> {
                    SairAplicacao();
                    option = 0;
                }
                default -> System.out.println("Opção Inválida...");
            }
        }
    }

    private void BuscarLivro(){
        String MenuBuscaLivro = """
            ========================================
                    BUSCA DE LIVROS
            ========================================
            
            [1] Buscar Multiplos Livros.
            [2] Buscar Livro por Titulo.
            
            [0] Sair
            """;

        int option = -1;
        while (option != 0 ) {
            System.out.println(MenuBuscaLivro);
            System.out.printf("\n Escolha uma opção: ");
            option = scanner.nextInt();
            scanner.nextLine();

            switch (option) {
                case 1 -> {
                    System.out.println("=====================");
                    var livros = livroService.BuscarLivro();
                    System.out.println(livros);
                }
                case 2 -> {
                    System.out.println("=====================");
                    System.out.println("Informe o Nome do livro: ");
                    String nomeLivro = scanner.nextLine();

                    var livro = livroService.BuscarLivroPorTitulo(nomeLivro);
                    System.out.println(livro.ExibirInformacoes());
                }
                default -> System.out.println("Opção Inválida...");
            }
        }
    }

    private void ListarLivro(){
        var livrosSalvos = livroService.ListarLivrosSalvos();
        if (livrosSalvos.isEmpty()){
            System.out.println("Nenhum livro salvo");
        } else {
            livrosSalvos.forEach(System.out::println);
        }
    }

    private void ListarLivroPorIdioma(){
        System.out.println("Informe um idioma do livro (ex: pt, en...): ");
        String idioma = scanner.nextLine();

        var livroIdioma = livroService.ListarLivroPorIdioma(idioma);

        if (livroIdioma.isEmpty()){
            System.out.println("Nenhum livro encontrado");
        } else  {
            livroIdioma.forEach(System.out::println);
        }
    }

    private void ListarAutores(){
        var autoresSalvos = autorService.ListarAutores();

        if (autoresSalvos.isEmpty()){
            System.out.println("Nenhum autor cadastrado");
        } else {
            autoresSalvos.forEach(System.out::println);
        }
    }

    private void ListarAutoreVidosEmUmAno(){
        System.out.println("Infome um ano para buscar um autor: ");
        int ano = scanner.nextInt();
        scanner.nextLine();

        var autorVivo = autorService.ListarAutorVivoEmAno(ano);
        if (autorVivo.isEmpty()){
            System.out.println("Nenhum autor vivo encontrado nesse ano.");
        } else {
            autorVivo.forEach(a -> {
                        System.out.printf(
                                "Autor: %s (Nascimento: %d | Falescimento: %s) %n",
                                a.getNomeAutor(),
                                a.getAnoNascimento(),
                                a.getAnoFalescimento() == null ? "vivo" : a.getAnoFalescimento()
                        );
                    }
            );
        }
    }

    private boolean SairAplicacao(){
        System.out.println("Saindo da aplicação");
        return false;

    }

}
