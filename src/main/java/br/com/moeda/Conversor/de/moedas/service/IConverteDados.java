package br.com.moeda.Conversor.de.moedas.service;

public interface IConverteDados {
    <T> T obterdados(String json, Class<T> classe);
}
