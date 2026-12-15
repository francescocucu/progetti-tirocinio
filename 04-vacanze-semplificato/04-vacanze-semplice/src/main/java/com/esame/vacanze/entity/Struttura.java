package com.esame.vacanze.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Struttura
 */
@Entity 
@Table (name = "strutture")
public class Struttura {

@Id 
@GeneratedValue (strategy = GenerationType.IDENTITY)
private Integer id;

@Column (nullable = false, unique = true)
private String nome;

private String localita;
private String tipo;
private Integer fascia;
private String servizi;

public Integer getId() {
    return id;
}
public String getNome() {
    return nome;
}
public void setNome(String nome) {
    this.nome = nome;
}
public String getLocalita() {
    return localita;
}
public void setLocalita(String localita) {
    this.localita = localita;
}
public String getTipo() {
    return tipo;
}
public void setTipo(String tipo) {
    this.tipo = tipo;
}
public Integer getFascia() {
    return fascia;
}
public void setFascia(Integer fascia) {
    this.fascia = fascia;
}
public String getServizi() {
    return servizi;
}
public void setServizi(String servizi) {
    this.servizi = servizi;
}
public Struttura() {
}





}
