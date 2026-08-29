package br.com.fretesmvc.model;

import java.util.UUID;

public class Rota {

    private final UUID id = UUID.randomUUID();
    private String origem;
    private String destino;
    private double distanciaKm;

    public Rota(String origem, String destino, double distanciaKm) {
        this.origem = origem;
        this.destino = destino;
        this.distanciaKm = distanciaKm;
    }

    public UUID getId() {
        return id;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    @Override
    public String toString() {
        return origem + " → " + destino + " (" + distanciaKm + " km)";
    }
}
