package entidades;

import java.time.LocalDate;

import enums.Prioridade;
import enums.StatusTarefa;

public class Tarefa {

    private long id;
    private String titulo;
    private String descriçao;
    private LocalDate dataCriacao;
    private LocalDate dataConclucao;
    private Prioridade Prioridade;
    private StatusTarefa status;
    private Projeto projeto;
    private Usuario usuario;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescriçao() {
        return descriçao;
    }

    public void setDescriçao(String descriçao) {
        this.descriçao = descriçao;
    }

    public LocalDate getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDate dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public LocalDate getDataConclucao() {
        return dataConclucao;
    }

    public void setDataConclucao(LocalDate dataConclucao) {
        this.dataConclucao = dataConclucao;
    }

    public Prioridade getPrioridade() {
        return Prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        Prioridade = prioridade;
    }

    public StatusTarefa getStatus() {
        return status;
    }

    public void setStatus(StatusTarefa status) {
        this.status = status;
    }

    public Projeto getProjeto() {
        return projeto;
    }

    public void setProjeto(Projeto projeto) {
        this.projeto = projeto;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Tarefa() {

    }

    public Tarefa(long id, String titulo, String descriçao, LocalDate dataCriacao, LocalDate dataConclucao,
            enums.Prioridade prioridade, StatusTarefa status, Projeto projeto, Usuario usuario) {
        this.id = id;
        this.titulo = titulo;
        this.descriçao = descriçao;
        this.dataCriacao = dataCriacao;
        this.dataConclucao = dataConclucao;
        Prioridade = prioridade;
        this.status = status;
        this.projeto = projeto;
        this.usuario = usuario;
    }

}
