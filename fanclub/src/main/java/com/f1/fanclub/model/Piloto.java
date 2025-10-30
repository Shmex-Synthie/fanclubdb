package com.f1.fanclub.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Piloto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomeCompleto;
    private Integer idade;
    private String nacionalidade;
    private String equipes; // comma-separated
    private Integer anoEntrada;
    private Integer anoSaida;
    private Integer pontos;
    private Integer titulos;
    private String imagemUrl;

    public Piloto() {}

    // getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }
    public Integer getIdade() { return idade; }
    public void setIdade(Integer idade) { this.idade = idade; }
    public String getNacionalidade() { return nacionalidade; }
    public void setNacionalidade(String nacionalidade) { this.nacionalidade = nacionalidade; }
    public String getEquipes() { return equipes; }
    public void setEquipes(String equipes) { this.equipes = equipes; }
    public Integer getAnoEntrada() { return anoEntrada; }
    public void setAnoEntrada(Integer anoEntrada) { this.anoEntrada = anoEntrada; }
    public Integer getAnoSaida() { return anoSaida; }
    public void setAnoSaida(Integer anoSaida) { this.anoSaida = anoSaida; }
    public Integer getPontos() { return pontos; }
    public void setPontos(Integer pontos) { this.pontos = pontos; }
    public Integer getTitulos() { return titulos; }
    public void setTitulos(Integer titulos) { this.titulos = titulos; }
    public String getImagemUrl() { return imagemUrl; }
    public void setImagemUrl(String imagemUrl) { this.imagemUrl = imagemUrl; }
}
