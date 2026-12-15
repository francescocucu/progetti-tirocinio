package com.esame.arte.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.esame.arte.dto.MuseoDTO;
import com.esame.arte.dto.MuseoForm;
import com.esame.arte.entity.Museo;
import com.esame.arte.mapper.Mapper;
import com.esame.arte.repository.MuseoRepository;
import com.esame.arte.repository.OperaRepository;

import jakarta.transaction.Transactional;

@Service
public class MuseoService {

    @Autowired
    private MuseoRepository MuseoRepository;
    @Autowired
    private Mapper mapper;
    @Autowired
    private OperaRepository OperaRepository;

    /*
     * l'alternativa all'@autowired è il costruttore di MuseoService:
     * 
     * private final MuseoRepository MuseoRepository;
     * private final Mapper mapper;
     * 
     * public MuseoService(MuseoRepository MuseoRepository, Mapper
     * mapper) {
     * this.MuseoRepository = MuseoRepository;
     * this.mapper = mapper;
     * }
     */

    public List<MuseoDTO> findAll() {

        List<Museo> musei = MuseoRepository.findAll();
        List<MuseoDTO> risultato = new ArrayList<>();

        for (Museo Museo : musei) { 
            risultato.add(mapper.convertMuseoToMuseoDTO(Museo));
        }
        return risultato;

    }

    public MuseoDTO findById(Integer id) {
        Museo Museo = MuseoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Museo con id " + id + " non trovata"));

        return mapper.convertMuseoToMuseoDTO(Museo);
    }

    public List<MuseoDTO> findByFascia(Integer fascia) {
        List<Museo> musei = MuseoRepository.findByFascia(fascia);
        List<MuseoDTO> museiDTO = new ArrayList<>();
        for (Museo Museo : musei) {
            museiDTO.add(mapper.convertMuseoToMuseoDTO(Museo));
        }
        return museiDTO;
    }

    public void addMuseo(MuseoForm MuseoForm) {
        MuseoRepository.save(mapper.convertMuseoFormToMuseo(MuseoForm));
    }

    // nell'update il convert non si usa!!
    public void updateMuseo(Integer id, MuseoForm MuseoForm) {
        Museo Museo = MuseoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Museo con id " + id + " non trovato"));
        mapper.updateMuseo(Museo, MuseoForm);
        MuseoRepository.save(Museo);
    }


    // @Transactional: le operazioni di questo metodo vanno fatte "tutte o nessuna".
   
    // È anche OBBLIGATORIA per i metodi deleteBy... creati dal nome (es.
    // deleteByMuseoId).

    @Transactional
    public void deleteById(Integer id) {
        Museo Museo = MuseoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Museo con id " + id + " non trovata"));
        OperaRepository.deleteByMuseoId(id); //per cancellare le fk prima
        MuseoRepository.delete(Museo);
    }


}
