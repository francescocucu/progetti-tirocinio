package com.esame.vacanze.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.esame.vacanze.entity.Appartamento;

@Repository 
public interface AppartamentoRepository extends JpaRepository<Appartamento,Integer>{

    void deleteByStrutturaId(Integer id);
}
