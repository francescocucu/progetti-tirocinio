package com.esame.vacanze.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name = "appartamenti")
public class Appartamento {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column (nullable = false, unique = true) 
    private String numero;
    private Integer piano;
    private String tipo;
    private Integer metriQuadri;
    private String servizi;
    private Double prezzo;

    //"molti a uno", molti appartamenti per una struttura
    @ManyToOne 
  
    //dice a Hibernate come si chiama la colonna della foreign key nella tabella appartamenti
    @JoinColumn (name = "id_struttura")
    private Struttura struttura;

    public Integer getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Integer getPiano() {
        return piano;
    }

    public void setPiano(Integer piano) {
        this.piano = piano;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Integer getMetriQuadri() {
        return metriQuadri;
    }

    public void setMetriQuadri(Integer metriQuadri) {
        this.metriQuadri = metriQuadri;
    }

    public String getServizi() {
        return servizi;
    }

    public void setServizi(String servizi) {
        this.servizi = servizi;
    }

    public Double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(Double prezzo) {
        this.prezzo = prezzo;
    }

    public Struttura getStruttura() {
        return struttura;
    }

    public void setStruttura(Struttura struttura) {
        this.struttura = struttura;
    }

    public Appartamento() {
    }

    

    

}
