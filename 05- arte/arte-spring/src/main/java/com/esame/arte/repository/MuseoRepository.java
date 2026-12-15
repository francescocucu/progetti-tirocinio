package com.esame.arte.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.esame.arte.entity.Museo;

@Repository
public interface MuseoRepository extends JpaRepository<Museo, Integer>{



   public List<Museo> findByFascia(Integer fascia); // cerca musei per fascia 




}
