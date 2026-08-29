package br.com.fretesmvc.dao;

import br.com.fretesmvc.model.MotoristaVeiculoLink;
import java.util.*;
import java.util.stream.Collectors;
import java.util.UUID;

public class MotoristaVeiculoDAO {

    private final List<MotoristaVeiculoLink> lista = new ArrayList<>();

    public void salvar(MotoristaVeiculoLink l) {
        lista.add(l);
    }

    public boolean exists(UUID m, UUID v) {
        return lista.stream().anyMatch(x -> x.getMotoristaId().equals(m) && x.getVeiculoId().equals(v));
    }

    public List<MotoristaVeiculoLink> findByMotorista(UUID m) {
        return lista.stream().filter(x -> x.getMotoristaId().equals(m)).collect(Collectors.toList());
    }
}
