package br.com.brapi.cep.interfaces.controller;

import br.com.brapi.cep.application.usecase.BuscarCepUseCase;
import br.com.brapi.cep.domain.model.Endereco;
import br.com.brapi.cep.interfaces.dto.CepResponse;
import br.com.brapi.cep.interfaces.mapper.CepMapper;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/ceps")
public class CepController {

    private final BuscarCepUseCase buscarCepUseCase;
    private final CepMapper cepMapper;

    public CepController(BuscarCepUseCase buscarCepUseCase, CepMapper cepMapper) {
        this.buscarCepUseCase = buscarCepUseCase;
        this.cepMapper = cepMapper;
    }

    @GetMapping("/{cep}")
    public CepResponse buscarPorCep(@PathVariable String cep) {
        Endereco endereco = buscarCepUseCase.executar(cep);
        return cepMapper.toResponse(endereco);
    }
}