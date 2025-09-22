package br.com.kevin.reactivejava;

import java.time.LocalDate;

public class EventoDTO {

    private Long id;
    private TipoEvento tipo;
    private String nome;
    private LocalDate data;
    private String descricao;


    public EventoDTO() {
    }

    public EventoDTO(Long id, TipoEvento tipo, String nome, LocalDate data, String descricao) {
        this.id = id;
        this.tipo = tipo;
        this.nome = nome;
        this.data = data;
        this.descricao = descricao;
    }

    public static EventoDTO toDto(Eventos eventos) {
        return new EventoDTO(eventos.getId(),eventos.getTipo(),eventos.getNome(),eventos.getData(),eventos.getDescricao());
    }

    public Eventos toEntity (){
        Eventos eventos = new Eventos();
        eventos.setTipo(this.tipo);
        eventos.setNome(this.nome);
        eventos.setData(this.data);
        eventos.setDescricao(this.descricao);
        return eventos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public TipoEvento getTipo() {
        return tipo;
    }

    public void setTipo(TipoEvento tipo) {
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
