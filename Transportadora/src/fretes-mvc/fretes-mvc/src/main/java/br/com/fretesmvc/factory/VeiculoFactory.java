package br.com.fretesmvc.factory;

import br.com.fretesmvc.model.*;
import java.util.UUID;

public class VeiculoFactory {

    public static Veiculo criar(TipoVeiculo tipo, UUID transportadoraId, String placa, String modelo) {
        switch (tipo) {
            case MOTO:
                return new Moto(transportadoraId, placa, modelo);
            case CARRO:
                return new Carro(transportadoraId, placa, modelo);
            case CAMINHAO:
                return new Caminhao(transportadoraId, placa, modelo);
            default:
                throw new IllegalArgumentException("Tipo inválido");
        }
    }
}
