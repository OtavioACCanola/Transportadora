package br.com.fretesmvc.model;

import java.util.UUID;

public class MotoristaVeiculoLink {

    private final UUID id = UUID.randomUUID();
    private final UUID motoristaId;
    private final UUID veiculoId;

    public MotoristaVeiculoLink(UUID m, UUID v) {
        this.motoristaId = m;
        this.veiculoId = v;
    }

    public UUID getId() {
        return id;
    }

    public UUID getMotoristaId() {
        return motoristaId;
    }

    public UUID getVeiculoId() {
        return veiculoId;
    }
}
