package br.com.brapi.cep.infrastructure.dto;

public record BrasilApiCepResponse(
        String cep,
        String state,
        String city,
        String neighborhood,
        String street
) {
}
