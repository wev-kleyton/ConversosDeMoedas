package br.com.moeda.Conversor.de.moedas.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

public class ConverteDados  implements IConverteDados {

    private ObjectMapper mapper = new ObjectMapper();

    @Override
    public <T> T obterdados(String json, Class<T> classe) {
        return mapper.readValue(json, classe);
    }
}
