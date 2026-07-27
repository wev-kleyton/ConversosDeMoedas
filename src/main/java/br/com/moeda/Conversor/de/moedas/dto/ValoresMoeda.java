package br.com.moeda.Conversor.de.moedas.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

public record ValoresMoeda(@JsonProperty("high") String high) {
}
