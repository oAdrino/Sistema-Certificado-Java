package gestao_certificados.model;

import java.time.LocalDate;
import java.util.UUID;

public class Certificado {

    private UUID id;
    private String nome;
    private String descricao;
    private LocalDate dataEmissao;
    private Pessoa pessoa;

    public Certificado(UUID id, String nome, String descricao, LocalDate dataEmissao, Pessoa pessoa) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.dataEmissao = dataEmissao;
        this.pessoa = pessoa;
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

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    public void setDataEmissao(LocalDate dataEmissao) {
        this.dataEmissao = dataEmissao;
    }


    public Pessoa getPessoa() {
        return pessoa;
    }

    public void setPessoa(Pessoa pessoa) {
        this.pessoa = pessoa;
    }
}
