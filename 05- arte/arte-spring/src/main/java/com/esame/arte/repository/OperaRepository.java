package com.esame.arte.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.esame.arte.entity.Opera;

@Repository 
public interface OperaRepository extends JpaRepository<Opera,Integer>{

    void deleteByMuseoId(Integer id);
}
