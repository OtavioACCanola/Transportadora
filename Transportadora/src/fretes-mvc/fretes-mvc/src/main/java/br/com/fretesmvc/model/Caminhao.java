package br.com.fretesmvc.model;

import java.util.UUID;

public class Caminhao extends Veiculo {

    public Caminhao(UUID t, String p, String m) {
        super(t, p, m);
    }

    @Override
    public TipoVeiculo getTipo() {
        return TipoVeiculo.CAMINHAO;
    }
}
