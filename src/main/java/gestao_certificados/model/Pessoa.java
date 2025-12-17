package gestao_certificados.model;

import java.util.UUID;

public class Pessoa {


    private UUID id;
    private String nome;
    private String CPF;
    private String locacao;

    public Pessoa(){
    }

    public Pessoa(UUID id, String nome, String CPF, String locacao) {
        this.id = id;
        this.nome = nome;
        this.CPF = CPF;
        this.locacao = locacao;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public String getLocacao() {
        return locacao;
    }

    public void setLocacao(String locacao) {
        this.locacao = locacao;
    }
}
