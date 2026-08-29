package br.com.fretesmvc.controller;

import br.com.fretesmvc.dao.*;
import br.com.fretesmvc.model.*;
import java.util.*;
import java.util.stream.Collectors;
import java.time.*;
import java.util.UUID;

public class RelatorioController {

    private final FreteDAO freteDAO;
    private final TransportadoraDAO traDAO;
    private final MotoristaDAO motDAO;
    private final VeiculoDAO veiDAO;

    public RelatorioController(FreteDAO f, TransportadoraDAO t, MotoristaDAO m, VeiculoDAO v) {
        this.freteDAO = f;
        this.traDAO = t;
        this.motDAO = m;
        this.veiDAO = v;
    }

    public List<Frete> fretesDia(LocalDate d) {
        return freteDAO.findByPeriodo(d, d);
    }

    public List<Frete> fretesMes(YearMonth ym) {
        return freteDAO.findByPeriodo(ym.atDay(1), ym.atEndOfMonth());
    }

    public List<Frete> fretesPeriodo(LocalDate ini, LocalDate fim) {
        return freteDAO.findByPeriodo(ini, fim);
    }

    public Map<String, Double> consolidarPorMotorista(List<Frete> fretes) {
        Map<UUID, String> nomes = motDAO.listar().stream().collect(Collectors.toMap(Motorista::getId, Motorista::getNome));
        return fretes.stream().collect(Collectors.groupingBy(f -> nomes.getOrDefault(f.getMotoristaId(), "(?)"), Collectors.summingDouble(Frete::getValor)));
    }

    public Map<String, Double> consolidarPorVeiculo(List<Frete> fretes) {
        Map<UUID, String> vv = veiDAO.listar().stream().collect(Collectors.toMap(Veiculo::getId, v -> v.getTipo() + "/" + v.getPlaca()));
        return fretes.stream().collect(Collectors.groupingBy(f -> vv.getOrDefault(f.getVeiculoId(), "(?)"), Collectors.summingDouble(Frete::getValor)));
    }

    public Map<String, Double> consolidarPorTransportadora(List<Frete> fretes) {
        Map<UUID, String> tt = traDAO.listar().stream().collect(Collectors.toMap(Transportadora::getId, Transportadora::getRazaoSocial));
        return fretes.stream().collect(Collectors.groupingBy(f -> tt.getOrDefault(f.getTransportadoraId(), "(?)"), Collectors.summingDouble(Frete::getValor)));
    }
}
