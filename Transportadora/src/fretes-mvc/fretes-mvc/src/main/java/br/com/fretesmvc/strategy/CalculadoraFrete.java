package br.com.fretesmvc.strategy;

import br.com.fretesmvc.model.*;

public interface CalculadoraFrete {

    double calcular(Veiculo v, Rota r);
}
