package br.com.cursospringalura.buscadorfipe.service;

import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.type.CollectionType;

import java.util.List;

public class ConverteDadosLista implements IConverteDadosLista {


    private ObjectMapper mapper = new ObjectMapper();


    @Override
    public <T> List<T> obterDados(String json, Class<T> classe) {
        CollectionType lista = mapper.getTypeFactory()
                .constructCollectionType(List.class, classe);
        return mapper.readValue(json, lista);
    }
}
