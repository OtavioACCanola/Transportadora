package br.com.fretesmvc.model;

import java.util.UUID;

public class Moto extends Veiculo {

    public Moto(UUID t, String p, String m) {
        super(t, p, m);
    }

    @Override
    public TipoVeiculo getTipo() {
        return TipoVeiculo.MOTO;
    }
}
