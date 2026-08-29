package br.com.fretesmvc.controller;

import br.com.fretesmvc.dao.RotaDAO;
import br.com.fretesmvc.exception.RegraNegocioException;
import br.com.fretesmvc.model.Rota;
import java.util.*;

public class RotaController {

    private final RotaDAO dao;

    public RotaController(RotaDAO d) {
        this.dao = d;
    }

    public void cadastrar(String origem, String destino, double km) {
        if (Validators.isBlank(origem) || Validators.isBlank(destino) || km <= 0) {
            throw new RegraNegocioException("Origem, destino e distância > 0 são obrigatórios");
        }
        dao.salvar(new Rota(origem, destino, km));
    }

    public List<Rota> listar() {
        return dao.listar();
    }
}
