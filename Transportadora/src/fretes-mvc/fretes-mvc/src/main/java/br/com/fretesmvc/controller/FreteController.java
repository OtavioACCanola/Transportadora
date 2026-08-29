package br.com.fretesmvc.controller;

import br.com.fretesmvc.dao.*;
import br.com.fretesmvc.exception.RegraNegocioException;
import br.com.fretesmvc.model.*;
import br.com.fretesmvc.strategy.CalculadoraFrete;
import java.util.*;
import java.time.*;
import java.util.UUID;

public class FreteController {

    private final FreteDAO freteDAO;
    private final VeiculoDAO veiculoDAO;
    private final RotaDAO rotaDAO;
    private final CalculadoraFrete calc;

    public FreteController(FreteDAO f, VeiculoDAO v, RotaDAO r, CalculadoraFrete c) {
        this.freteDAO = f;
        this.veiculoDAO = v;
        this.rotaDAO = r;
        this.calc = c;
    }

    public double calcularValor(UUID veiculoId, UUID rotaId) {
        var v = veiculoDAO.findById(veiculoId).orElseThrow(() -> new RegraNegocioException("Veículo não encontrado"));
        var r = rotaDAO.findById(rotaId).orElseThrow(() -> new RegraNegocioException("Rota não encontrada"));
        return calc.calcular(v, r);
    }

    public void registrarFrete(UUID transportadoraId, UUID motoristaId, UUID veiculoId, UUID rotaId) {
        double valor = calcularValor(veiculoId, rotaId);
        freteDAO.salvar(new Frete(transportadoraId, motoristaId, veiculoId, rotaId, LocalDateTime.now(), valor));
    }
}
