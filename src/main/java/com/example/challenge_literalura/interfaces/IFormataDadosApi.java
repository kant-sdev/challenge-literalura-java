package com.example.challenge_literalura.interfaces;

public interface IFormataDadosApi {
    <T> T FormataDadosApi(String json, Class<T> classe);
}

