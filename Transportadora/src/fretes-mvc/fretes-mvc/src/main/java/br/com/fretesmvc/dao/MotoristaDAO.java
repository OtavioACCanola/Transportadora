package br.com.fretesmvc.dao;

import br.com.fretesmvc.model.*;
import java.util.*;
import java.util.stream.Collectors;
import java.util.UUID;

public class MotoristaDAO {

    private final List<Motorista> lista = new ArrayList<>();

    public void salvar(Motorista m) {
        lista.add(m);
    }

    public List<Motorista> listar() {
        return new ArrayList<>(lista);
    }

    public Optional<Motorista> findById(UUID id) {
        return lista.stream().filter(m -> m.getId().equals(id)).findFirst();
    }

    public List<Motorista> findByTransportadora(UUID t) {
        return lista.stream().filter(m -> m.getTransportadoraId().equals(t)).collect(Collectors.toList());
    }
}
