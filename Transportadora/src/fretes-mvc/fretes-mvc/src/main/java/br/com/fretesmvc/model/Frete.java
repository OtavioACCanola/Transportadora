package br.com.fretesmvc.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Frete {

    private final UUID id = UUID.randomUUID();
    private final UUID transportadoraId;
    private final UUID motoristaId;
    private final UUID veiculoId;
    private final UUID rotaId;
    private final LocalDateTime dataHora;
    private final double valor;

    public Frete(UUID transportadoraId, UUID motoristaId, UUID veiculoId, UUID rotaId, LocalDateTime dataHora, double valor) {
        this.transportadoraId = transportadoraId;
        this.motoristaId = motoristaId;
        this.veiculoId = veiculoId;
        this.rotaId = rotaId;
        this.dataHora = dataHora;
        this.valor = valor;
    }

    public UUID getId() {
        return id;
    }

    public UUID getTransportadoraId() {
        return transportadoraId;
    }

    public UUID getMotoristaId() {
        return motoristaId;
    }

    public UUID getVeiculoId() {
        return veiculoId;
    }

    public UUID getRotaId() {
        return rotaId;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public double getValor() {
        return valor;
    }
}
