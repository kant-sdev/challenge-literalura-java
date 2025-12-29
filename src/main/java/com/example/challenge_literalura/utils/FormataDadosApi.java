package com.example.challenge_literalura.utils;

import com.example.challenge_literalura.interfaces.IFormataDadosApi;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

@Component
public class FormataDadosApi implements IFormataDadosApi {
    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T FormataDadosApi(String json, Class<T> classe) {
        try{
            return  mapper.readValue(json, classe);
        } catch (JsonMappingException e) {
            throw new RuntimeException(e);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }
}
