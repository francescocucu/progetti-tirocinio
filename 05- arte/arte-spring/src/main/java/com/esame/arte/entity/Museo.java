package com.esame.arte.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Museo
 */
@Entity 
@Table (name = "musei")
public class Museo {

@Id 
@GeneratedValue (strategy = GenerationType.IDENTITY)
private Integer id;

@Column (nullable = false, unique = true)
private String nome;

private String citta;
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
public String getCitta() {
    return citta;
}
public void setCitta(String citta) {
    this.citta = citta;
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
public Museo() {
}





}
