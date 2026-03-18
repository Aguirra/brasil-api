package br.com.brapi.cep.infrastructure.client;

import br.com.brapi.cep.infrastructure.dto.BrasilApiCepResponse;
import br.com.brapi.cep.infrastructure.exception.BrasilApiIntegrationException;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class BrasilApiCepClient {

    private final RestClient restClient;

    public BrasilApiCepClient(RestClient restClient) {
        this.restClient = restClient;
    }

    public BrasilApiCepResponse buscarPorCep(String cep) {
        try {
            return restClient.get()
                    .uri("/api/cep/v1/{cep}", cep)
                    .retrieve()
                    .onStatus(HttpStatusCode::isError, (request, response) -> {
                        throw new BrasilApiIntegrationException(
                                "Erro ao consultar CEP na BrasilAPI: " + cep
                        );
                    })
                    .body(BrasilApiCepResponse.class);
        } catch (Exception e) {
            throw new BrasilApiIntegrationException(
                    "Falha na comunicação com a BrasilAPI para o CEP: " + cep, e
            );
        }
    }

}
