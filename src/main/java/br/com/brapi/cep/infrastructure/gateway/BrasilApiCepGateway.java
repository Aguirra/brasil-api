package br.com.brapi.cep.infrastructure.gateway;

import br.com.brapi.cep.application.port.outbound.BuscarCepPort;
import br.com.brapi.cep.domain.model.Endereco;
import br.com.brapi.cep.domain.valueobject.Cep;
import br.com.brapi.cep.infrastructure.client.BrasilApiCepClient;
import br.com.brapi.cep.infrastructure.dto.BrasilApiCepResponse;
import br.com.brapi.cep.infrastructure.mapper.BrasilApiCepResponseMapper;
import org.springframework.stereotype.Component;

@Component
public class BrasilApiCepGateway implements BuscarCepPort {


    private final BrasilApiCepClient brasilApiCepClient;
    private final BrasilApiCepResponseMapper cepResponseMapper;

    public BrasilApiCepGateway(BrasilApiCepClient brasilApiCepClient,
                               BrasilApiCepResponseMapper cepResponseMapper) {
        this.brasilApiCepClient = brasilApiCepClient;
        this.cepResponseMapper = cepResponseMapper;
    }

    @Override
    public Endereco buscarPorCep(Cep cep) {
        BrasilApiCepResponse response = brasilApiCepClient.buscarPorCep(cep.getValor());
        return cepResponseMapper.toDomain(response);
    }

}
