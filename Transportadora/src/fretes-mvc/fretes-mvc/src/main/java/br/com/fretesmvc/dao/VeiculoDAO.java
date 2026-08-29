package br.com.fretesmvc.dao;

import br.com.fretesmvc.model.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.UUID;

public class VeiculoDAO {

    private final List<Veiculo> lista = new ArrayList<>();

    public void salvar(Veiculo v) {
        lista.add(v);
    }

    public List<Veiculo> listar() {
        return new ArrayList<>(lista);
    }

    public Optional<Veiculo> findById(UUID id) {
        return lista.stream().filter(v -> v.getId().equals(id)).findFirst();
    }

    public List<Veiculo> findByTransportadora(UUID t) {
        return lista.stream().filter(v -> v.getTransportadoraId().equals(t)).collect(Collectors.toList());
    }
}
