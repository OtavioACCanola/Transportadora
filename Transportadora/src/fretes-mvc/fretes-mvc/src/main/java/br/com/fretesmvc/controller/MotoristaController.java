package br.com.fretesmvc.controller;

import br.com.fretesmvc.dao.*;
import br.com.fretesmvc.exception.RegraNegocioException;
import br.com.fretesmvc.model.*;
import java.util.*;
import java.util.UUID;

public class MotoristaController {

    private final MotoristaDAO dao;
    private final TransportadoraDAO transportadoraDAO;

    public MotoristaController(MotoristaDAO d, TransportadoraDAO t) {
        this.dao = d;
        this.transportadoraDAO = t;
    }

    public void cadastrar(UUID transportadoraId, String nome, String cpf, String cnh, String tel) {
        if (transportadoraId == null || Validators.isBlank(nome) || Validators.isBlank(cpf) || Validators.isBlank(cnh)) {
            throw new RegraNegocioException("Transportadora, nome, CPF e CNH são obrigatórios");
        }
        if (!Validators.cpfValido(cpf)) {
            throw new RegraNegocioException("CPF inválido");
        }
        boolean existe = transportadoraDAO.listar().stream().anyMatch(x -> x.getId().equals(transportadoraId));
        if (!existe) {
            throw new RegraNegocioException("Transportadora inexistente");
        }
        dao.salvar(new Motorista(transportadoraId, nome, cpf, cnh, tel));
    }

    public List<Motorista> listar() {
        return dao.listar();
    }

    public List<Motorista> listarPorTransportadora(UUID t) {
        return dao.findByTransportadora(t);
    }
}
