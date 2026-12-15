package com.esame.arte.mapper;

import org.springframework.stereotype.Component;

import com.esame.arte.dto.MuseoDTO;
import com.esame.arte.dto.MuseoForm;
import com.esame.arte.entity.Museo;



@Component 
public class Mapper {


    public MuseoDTO convertMuseoToMuseoDTO (Museo Museo){
        
        MuseoDTO MuseoDTO = new MuseoDTO();

        MuseoDTO.setId(Museo.getId());
        MuseoDTO.setNome(Museo.getNome());
        MuseoDTO.setCitta(Museo.getCitta());
        MuseoDTO.setFascia(Museo.getFascia());
        MuseoDTO.setTipo(Museo.getTipo());
        MuseoDTO.setServizi(Museo.getServizi());
       
        return MuseoDTO;
    }

    public Museo convertMuseoFormToMuseo (MuseoForm MuseoForm){
        Museo Museo = new Museo();

        Museo.setNome(MuseoForm.getNome());
        Museo.setCitta(MuseoForm.getCitta());
        Museo.setFascia(MuseoForm.getFascia());
        Museo.setTipo(MuseoForm.getTipo());
        Museo.setServizi(MuseoForm.getServizi());
        
        return Museo;

    }

    public void updateMuseo(Museo Museo, MuseoForm MuseoForm){
        Museo.setNome(MuseoForm.getNome());
        Museo.setCitta(MuseoForm.getCitta());
        Museo.setFascia(MuseoForm.getFascia());
        Museo.setTipo(MuseoForm.getTipo());
        Museo.setServizi(MuseoForm.getServizi());
    }

}
