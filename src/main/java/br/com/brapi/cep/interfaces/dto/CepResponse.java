package br.com.brapi.cep.interfaces.dto;

public record CepResponse(
        String cep,
        String state,
        String city,
        String neighborhood,
        String street
) {
}