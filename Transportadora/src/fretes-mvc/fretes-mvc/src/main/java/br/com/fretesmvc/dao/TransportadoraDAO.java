package br.com.fretesmvc.dao;

import br.com.fretesmvc.model.Transportadora;
import java.util.*;

public class TransportadoraDAO {

    private final List<Transportadora> lista = new ArrayList<>();

    public void salvar(Transportadora t) {
        lista.add(t);
    }

    public List<Transportadora> listar() {
        return new ArrayList<>(lista);
    }
}
