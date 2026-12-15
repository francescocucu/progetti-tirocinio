package com.esame.arte.dto;

public class MuseoForm {

    public String nome;
    public String citta;
    public String tipo;
    public Integer fascia;
    public String servizi;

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
    public MuseoForm() {
    }
   

    
    

}
