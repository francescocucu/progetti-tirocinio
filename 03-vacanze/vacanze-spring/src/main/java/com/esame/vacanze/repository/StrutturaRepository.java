package com.esame.vacanze.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.esame.vacanze.entity.Struttura;

@Repository
public interface StrutturaRepository extends JpaRepository<Struttura, Integer>{

    public Optional<Struttura> findByNome(String nome);  // punto 3b: strutture per fascia


    public List<Struttura> findByFascia(Integer fascia); // punti 3c e 3d: cerca per nome

/*findByFascia restituisce una lista, perché le strutture con 3 stelle possono essere tante;
findByNome restituisce un Optional, perché il nome è unico: al massimo una struttura.*/


    public void deletedeleteByNome (String nome);

}
