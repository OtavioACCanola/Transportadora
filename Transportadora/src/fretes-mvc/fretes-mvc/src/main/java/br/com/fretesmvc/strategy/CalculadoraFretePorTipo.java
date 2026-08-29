package br.com.fretesmvc.strategy;

import br.com.fretesmvc.model.*;

public class CalculadoraFretePorTipo implements CalculadoraFrete {

    @Override
    public double calcular(Veiculo v, Rota r) {
        return v.getTipo().getCustoPorKm() * r.getDistanciaKm();
    }
}
