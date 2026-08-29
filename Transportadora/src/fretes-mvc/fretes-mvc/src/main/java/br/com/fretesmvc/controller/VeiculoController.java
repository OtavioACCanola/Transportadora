package br.com.fretesmvc.controller;

import br.com.fretesmvc.dao.*;
import br.com.fretesmvc.exception.RegraNegocioException;
import br.com.fretesmvc.model.*;
import br.com.fretesmvc.factory.VeiculoFactory;
import java.util.*;
import java.util.UUID;

public class VeiculoController {

    private final VeiculoDAO veiculoDAO;
    private final TransportadoraDAO transportadoraDAO;

    public VeiculoController(VeiculoDAO v, TransportadoraDAO t) {
        this.veiculoDAO = v;
        this.transportadoraDAO = t;
    }

    public void cadastrar(UUID transportadoraId, TipoVeiculo tipo, String placa, String modelo) {
        if (transportadoraId == null || tipo == null || Validators.isBlank(placa)) {
            throw new RegraNegocioException("Transportadora, tipo e placa são obrigatórios");
        }
        boolean existe = transportadoraDAO.listar().stream().anyMatch(x -> x.getId().equals(transportadoraId));
        if (!existe) {
            throw new RegraNegocioException("Transportadora inexistente");
        }
        Veiculo v = VeiculoFactory.criar(tipo, transportadoraId, placa, modelo);
        veiculoDAO.salvar(v);
    }

    public List<Veiculo> listar() {
        return veiculoDAO.listar();
    }

    public List<Veiculo> listarPorTransportadora(UUID t) {
        return veiculoDAO.findByTransportadora(t);
    }
}
