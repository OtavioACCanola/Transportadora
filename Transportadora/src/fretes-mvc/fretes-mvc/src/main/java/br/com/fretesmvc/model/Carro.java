package br.com.fretesmvc.model;

import java.util.UUID;

public class Carro extends Veiculo {

    public Carro(UUID t, String p, String m) {
        super(t, p, m);
    }

    @Override
    public TipoVeiculo getTipo() {
        return TipoVeiculo.CARRO;
    }
}
