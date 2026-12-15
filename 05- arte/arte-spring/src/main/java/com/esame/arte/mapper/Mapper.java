package com.esame.arte.mapper;

import org.springframework.stereotype.Component;

import com.esame.arte.dto.MuseoDTO;
import com.esame.arte.dto.MuseoForm;
import com.esame.arte.entity.Museo;



@Component 
public class Mapper {


    public MuseoDTO convertMuseoToMuseoDTO (Museo museo){
        
        MuseoDTO museoDTO = new MuseoDTO();

        museoDTO.setId(museo.getId());
        museoDTO.setNome(museo.getNome());
        museoDTO.setCitta(museo.getCitta());
        museoDTO.setFascia(museo.getFascia());
        museoDTO.setTipo(museo.getTipo());
        museoDTO.setServizi(museo.getServizi());
       
        return museoDTO;
    }

    public Museo convertMuseoFormToMuseo (MuseoForm museoForm){
        Museo museo = new Museo();

        museo.setNome(museoForm.getNome());
        museo.setCitta(museoForm.getCitta());
        museo.setFascia(museoForm.getFascia());
        museo.setTipo(museoForm.getTipo());
       museo.setServizi(museoForm.getServizi());
        
        return museo;

    }

    public void updateMuseo(Museo museo, MuseoForm museoForm){
        museo.setNome(museoForm.getNome());
        museo.setCitta(museoForm.getCitta());
        museo.setFascia(museoForm.getFascia());
        museo.setTipo(museoForm.getTipo());
        museo.setServizi(museoForm.getServizi());
    }

}
