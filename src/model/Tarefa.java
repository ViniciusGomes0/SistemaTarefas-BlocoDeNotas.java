package model;

import java.sql.Date;

public class Tarefa {
    private int id;
    private int usuarioId;
    private String titulo;
    private String descricao;
    private Date dataTarefa;

    // Construtor usado ao criar uma nova tarefa
    public Tarefa(int usuarioId, String titulo, String descricao, Date dataTarefa) {
        this.usuarioId = usuarioId;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataTarefa = dataTarefa;
    }

    // Construtor usado ao buscar do banco
    public Tarefa(int id, int usuarioId, String titulo, String descricao, Date dataTarefa) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataTarefa = dataTarefa;
    }

    // Getters e Setters
    public int getId() { return id; }
    public int getUsuarioId() { return usuarioId; }
    public String getTitulo() { return titulo; }
    public String getDescricao() { return descricao; }
    public Date getDataTarefa() { return dataTarefa; }

    public void setId(int id) { this.id = id; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public void setDataTarefa(Date dataTarefa) { this.dataTarefa = dataTarefa; }
}
