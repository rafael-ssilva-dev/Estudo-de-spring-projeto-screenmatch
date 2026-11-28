package br.com.rafa.Screematch.service;

import br.com.rafa.Screematch.model.DadosSerie;
import tools.jackson.databind.ObjectMapper;

public class ConverterDados implements Iconversor {

    ObjectMapper mapper = new ObjectMapper();



    @Override
    public <T> T obterDados(String json, Class<T> classe) {
        try {
            return mapper.readValue(json,classe);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
