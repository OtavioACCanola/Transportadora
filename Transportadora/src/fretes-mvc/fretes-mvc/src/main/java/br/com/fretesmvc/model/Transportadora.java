package br.com.fretesmvc.model;

import java.util.UUID;

public class Transportadora {

    private final UUID id = UUID.randomUUID();
    private String razaoSocial;
    private String cnpj;
    private String endereco;

    public Transportadora(String razaoSocial, String cnpj, String endereco) {
        this.razaoSocial = razaoSocial;
        this.cnpj = cnpj;
        this.endereco = endereco;
    }

    public UUID getId() {
        return id;
    }

    public String getRazaoSocial() {
        return razaoSocial;
    }

    public String getCnpj() {
        return cnpj;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setRazaoSocial(String v) {
        this.razaoSocial = v;
    }

    public void setCnpj(String v) {
        this.cnpj = v;
    }

    public void setEndereco(String v) {
        this.endereco = v;
    }

    @Override
    public String toString() {
        return razaoSocial + " (" + cnpj + ")";
    }
}
