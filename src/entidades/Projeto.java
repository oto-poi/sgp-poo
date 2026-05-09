package entidades;

import java.time.LocalDate;

import enums.StatusProjeto;

public class Projeto {
    private long id;
    private String nome;
    private String descriçao;
    private LocalDate dataInicio;
    private LocalDate DataFim;
    private StatusProjeto status;
    private Usuario responsavel;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescriçao() {
        return descriçao;
    }

    public void setDescriçao(String descriçao) {
        this.descriçao = descriçao;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return DataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        DataFim = dataFim;
    }

    public StatusProjeto getStatus() {
        return status;
    }

    public void setStatus(StatusProjeto status) {
        this.status = status;
    }

    public Usuario getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(Usuario responsavel) {
        this.responsavel = responsavel;
    }

    public Projeto() {

    }

    public Projeto(long id, String nome, String descriçao, LocalDate dataInicio, LocalDate dataFim,
            StatusProjeto status, Usuario responsavel) {
        this.id = id;
        this.nome = nome;
        this.descriçao = descriçao;
        this.dataInicio = dataInicio;
        DataFim = dataFim;
        this.status = status;
        this.responsavel = responsavel;
    }
}
