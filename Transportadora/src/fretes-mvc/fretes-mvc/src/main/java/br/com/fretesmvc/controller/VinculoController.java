package br.com.fretesmvc.controller;

import br.com.fretesmvc.dao.*;
import br.com.fretesmvc.exception.RegraNegocioException;
import br.com.fretesmvc.model.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.UUID;

public class VinculoController {

    private final MotoristaVeiculoDAO linkDAO;
    private final MotoristaDAO motDAO;
    private final VeiculoDAO veiDAO;
    private final TransportadoraDAO traDAO;

    public VinculoController(MotoristaVeiculoDAO l, MotoristaDAO m, VeiculoDAO v, TransportadoraDAO t) {
        this.linkDAO = l;
        this.motDAO = m;
        this.veiDAO = v;
        this.traDAO = t;
    }

    public void vincular(UUID motoristaId, UUID veiculoId) {
        var mot = motDAO.findById(motoristaId).orElseThrow(() -> new RegraNegocioException("Motorista não encontrado"));
        var vei = veiDAO.findById(veiculoId).orElseThrow(() -> new RegraNegocioException("Veículo não encontrado"));
        if (!mot.getTransportadoraId().equals(vei.getTransportadoraId())) {
            throw new RegraNegocioException("Motorista e veículo devem ser da mesma transportadora");
        }
        if (linkDAO.exists(motoristaId, veiculoId)) {
            throw new RegraNegocioException("Vínculo já existe");
        }
        linkDAO.salvar(new MotoristaVeiculoLink(motoristaId, veiculoId));
    }

    public java.util.List<Veiculo> listarVeiculosDoMotorista(UUID motoristaId) {
        var links = linkDAO.findByMotorista(motoristaId);
        var ids = links.stream().map(MotoristaVeiculoLink::getVeiculoId).collect(Collectors.toSet());
        return veiDAO.listar().stream().filter(v -> ids.contains(v.getId())).collect(Collectors.toList());
    }
}
