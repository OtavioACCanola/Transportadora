package br.com.fretesmvc.dao;

import br.com.fretesmvc.model.Rota;
import java.util.*;
import java.util.UUID;

public class RotaDAO {

    private final List<Rota> lista = new ArrayList<>();

    public void salvar(Rota r) {
        lista.add(r);
    }

    public List<Rota> listar() {
        return new ArrayList<>(lista);
    }

    public Optional<Rota> findById(UUID id) {
        return lista.stream().filter(r -> r.getId().equals(id)).findFirst();
    }
}
