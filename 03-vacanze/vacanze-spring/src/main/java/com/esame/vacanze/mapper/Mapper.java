package com.esame.vacanze.mapper;

import org.springframework.stereotype.Component;

import com.esame.vacanze.dto.StrutturaDTO;
import com.esame.vacanze.dto.StrutturaForm;
import com.esame.vacanze.entity.Struttura;

@Component 
public class Mapper {


    public StrutturaDTO convertStrutturaToStrutturaDTO (Struttura struttura){
        
        StrutturaDTO strutturaDTO = new StrutturaDTO();

        strutturaDTO.setId(struttura.getId());
        strutturaDTO.setNome(struttura.getNome());
        strutturaDTO.setLocalita(struttura.getLocalita());
        strutturaDTO.setFascia(struttura.getFascia());
        strutturaDTO.setTipo(struttura.getTipo());
        strutturaDTO.setServizi(struttura.getServizi());
       
        return strutturaDTO;
    }

    public Struttura convertStrutturaFormToStruttura (StrutturaForm strutturaForm){
        Struttura struttura = new Struttura();

        struttura.setNome(strutturaForm.getNome());
        struttura.setLocalita(strutturaForm.getLocalita());
        struttura.setFascia(strutturaForm.getFascia());
        struttura.setTipo(strutturaForm.getTipo());
        struttura.setServizi(strutturaForm.getServizi());
        
        return struttura;

    }

    public void updateStruttura(Struttura struttura, StrutturaForm strutturaForm){
        struttura.setNome(strutturaForm.getNome());
        struttura.setLocalita(strutturaForm.getLocalita());
        struttura.setFascia(strutturaForm.getFascia());
        struttura.setTipo(strutturaForm.getTipo());
        struttura.setServizi(strutturaForm.getServizi());
    }

}
