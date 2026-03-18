package br.com.brapi.cep.application.usecase;

import br.com.brapi.cep.application.port.outbound.BuscarCepPort;
import br.com.brapi.cep.domain.model.Endereco;
import br.com.brapi.cep.domain.valueobject.Cep;
import org.springframework.stereotype.Service;

@Service
public class BuscarCepUseCase {

    private final BuscarCepPort buscarCepPort;

    public BuscarCepUseCase(BuscarCepPort buscarCepPort) {
        this.buscarCepPort = buscarCepPort;
    }

    public Endereco executar(String valorCep) {
        Cep cep = new Cep(valorCep);
        return buscarCepPort.buscarPorCep(cep);
    }
}