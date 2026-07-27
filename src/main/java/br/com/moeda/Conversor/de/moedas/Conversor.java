package br.com.moeda.Conversor.de.moedas;

import br.com.moeda.Conversor.de.moedas.dto.ValoresMoeda;
import br.com.moeda.Conversor.de.moedas.model.Moeda;
import br.com.moeda.Conversor.de.moedas.service.ConsumoApi;
import br.com.moeda.Conversor.de.moedas.service.ConverteDados;
import br.com.moeda.Conversor.de.moedas.service.IConverteDados;
import tools.jackson.databind.JsonNode;

import java.util.Scanner;

public class Conversor {

    private final String ENDERECO = "https://economia.awesomeapi.com.br/json/last/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Selecione a moeda de origem!");
        System.out.println("Exemplos: Real (BRL), Dólar (USD), Euro (EUR), Libra Esterlina (GBP)");
        String moedaDeOrigem = scanner.nextLine();
        System.out.println("Selecione a moeda de destino!");
        String moedaDeDestino = scanner.nextLine();
        System.out.println("Informe o valor a ser convertido!");
        String valor =  scanner.nextLine();


        System.out.println("Moedas Slecionadas! : " + moedaDeOrigem.toUpperCase() + " - " + moedaDeDestino.toUpperCase() + " - " + valor);
        String retorno = new Conversor().getMoedas(moedaDeOrigem, moedaDeDestino);
        System.out.println(retorno);


    }

    private String getMoedas(String moedaOrigem, String moedaDestino){
        System.out.println("Executando busca de moedas!");

        var json = new ConsumoApi().obterMoedas(ENDERECO + moedaDestino +"-"+ moedaOrigem);
        ValoresMoeda moeda = new ConverteDados().obterdados(json, ValoresMoeda.class);
//        System.out.println(moeda.get);
        return json.toString();
    }
}
