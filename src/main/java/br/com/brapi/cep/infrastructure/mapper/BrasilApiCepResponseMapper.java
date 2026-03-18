package br.com.brapi.cep.infrastructure.mapper;

import br.com.brapi.cep.domain.model.Endereco;
import br.com.brapi.cep.domain.valueobject.Cep;
import br.com.brapi.cep.infrastructure.dto.BrasilApiCepResponse;
import org.springframework.stereotype.Component;

@Component
public class BrasilApiCepResponseMapper {

    public Endereco toDomain (BrasilApiCepResponse response) {
        return new Endereco(
                new Cep(response.cep()),
                response.state(),
                response.city(),
                response.neighborhood(),
                response.street()
        );
    }
}
