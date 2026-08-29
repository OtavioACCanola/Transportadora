package br.com.fretesmvc.model;

import java.util.UUID;

public class Motorista {

    private final UUID id = UUID.randomUUID();
    private final UUID transportadoraId;
    private String nome;
    private String cpf;
    private String cnh;
    private String telefone;

    public Motorista(UUID transportadoraId, String nome, String cpf, String cnh, String telefone) {
        this.transportadoraId = transportadoraId;
        this.nome = nome;
        this.cpf = cpf;
        this.cnh = cnh;
        this.telefone = telefone;
    }

    public UUID getId() {
        return id;
    }

    public UUID getTransportadoraId() {
        return transportadoraId;
    }

    public String getNome() {
        return nome;
    }

    public String getCpf() {
        return cpf;
    }

    public String getCnh() {
        return cnh;
    }

    public String getTelefone() {
        return telefone;
    }

    @Override
    public String toString() {
        return nome + " (" + cpf + ")";
    }
}
