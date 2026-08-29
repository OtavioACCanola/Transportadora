package br.com.fretesmvc.controller;

import br.com.fretesmvc.dao.TransportadoraDAO;
import br.com.fretesmvc.exception.RegraNegocioException;
import br.com.fretesmvc.model.Transportadora;
import java.util.List;

public class TransportadoraController {

    private final TransportadoraDAO dao;

    public TransportadoraController(TransportadoraDAO d) {
        this.dao = d;
    }

    public void cadastrar(String razao, String cnpj, String endereco) {
        if (Validators.isBlank(razao) || Validators.isBlank(cnpj)) {
            throw new RegraNegocioException("Razão social e CNPJ são obrigatórios");
        }
        if (!Validators.cnpjValido(cnpj)) {
            throw new RegraNegocioException("CNPJ inválido");
        }
        dao.salvar(new Transportadora(razao, cnpj, endereco));
    }

    public List<Transportadora> listar() {
        return dao.listar();
    }
}
