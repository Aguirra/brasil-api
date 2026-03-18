package br.com.brapi.cep.interfaces.mapper;

import br.com.brapi.cep.domain.model.Endereco;
import br.com.brapi.cep.interfaces.dto.CepResponse;
import org.springframework.stereotype.Component;

@Component
public class CepMapper {

    public CepResponse toResponse(Endereco endereco) {
        return new CepResponse(
                endereco.getCep().getValor(),
                endereco.getState(),
                endereco.getCity(),
                endereco.getNeighborhood(),
                endereco.getStreet()
        );
    }
}