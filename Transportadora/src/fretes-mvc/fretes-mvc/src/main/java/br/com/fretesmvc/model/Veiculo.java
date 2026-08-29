package br.com.fretesmvc.model;

import java.util.UUID;

public abstract class Veiculo {

    private final UUID id = UUID.randomUUID();
    private final UUID transportadoraId;
    private String placa;
    private String modelo;

    public Veiculo(UUID transportadoraId, String placa, String modelo) {
        this.transportadoraId = transportadoraId;
        this.placa = placa;
        this.modelo = modelo;
    }

    public UUID getId() {
        return id;
    }

    public UUID getTransportadoraId() {
        return transportadoraId;
    }

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setPlaca(String p) {
        this.placa = p;
    }

    public void setModelo(String m) {
        this.modelo = m;
    }

    public abstract TipoVeiculo getTipo();

    @Override
    public String toString() {
        return getTipo() + "/" + placa + " (" + modelo + ")";
    }
}
