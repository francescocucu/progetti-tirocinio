package com.esame.vacanze.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.esame.vacanze.dto.StrutturaDTO;
import com.esame.vacanze.dto.StrutturaForm;
import com.esame.vacanze.entity.Struttura;
import com.esame.vacanze.mapper.Mapper;
import com.esame.vacanze.repository.AppartamentoRepository;
import com.esame.vacanze.repository.StrutturaRepository;

import jakarta.transaction.Transactional;

@Service
public class StrutturaService {

    @Autowired
    private StrutturaRepository strutturaRepository;
    @Autowired
    private Mapper mapper;
    @Autowired
    private AppartamentoRepository appartamentoRepository;

    /*
     * l'alternativa all'@autowired è il costruttore di StrutturaService:
     * 
     * private final StrutturaRepository strutturaRepository;
     * private final Mapper mapper;
     * 
     * public StrutturaService(StrutturaRepository strutturaRepository, Mapper
     * mapper) {
     * this.strutturaRepository = strutturaRepository;
     * this.mapper = mapper;
     * }
     */

    public List<StrutturaDTO> findAll() {

        List<Struttura> strutture = strutturaRepository.findAll();
        List<StrutturaDTO> risultato = new ArrayList<>();

        for (Struttura struttura : strutture) { // per ogni oggetto struttura tra le strutture trovate...
            risultato.add(mapper.convertStrutturaToStrutturaDTO(struttura));
        }
        return risultato;

    }

    public StrutturaDTO findById(Integer id) {
        Struttura struttura = strutturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Struttura con id " + id + " non trovata"));

        return mapper.convertStrutturaToStrutturaDTO(struttura);
    }

    public List<StrutturaDTO> findByFascia(Integer fascia) {
        List<Struttura> strutture = strutturaRepository.findByFascia(fascia);
        List<StrutturaDTO> struttureDTO = new ArrayList<>();
        for (Struttura struttura : strutture) {
            struttureDTO.add(mapper.convertStrutturaToStrutturaDTO(struttura));
        }
        return struttureDTO;
    }

    public void addStruttura(StrutturaForm strutturaForm) {
        strutturaRepository.save(mapper.convertStrutturaFormToStruttura(strutturaForm));
    }

    // nell'update il convert non si usa!!
    public void updateStruttura(Integer id, StrutturaForm strutturaForm) {
        Struttura struttura = strutturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Struttura con id " + id + " non trovata"));
        mapper.updateStruttura(struttura, strutturaForm);
        strutturaRepository.save(struttura);
    }

    public void updateFasciaByNome(String nome, Integer nuovaFascia) {
        Struttura struttura = strutturaRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Struttura con nome " + nome + " non trovata"));
        if (nuovaFascia < 1 || nuovaFascia > 5) {
            throw new RuntimeException("La fascia deve essere tra 1 e 5");
        }
        struttura.setFascia(nuovaFascia);
        strutturaRepository.save(struttura);

    }

    // @Transactional: le operazioni di questo metodo vanno fatte "tutte o nessuna".
    // Qui ne facciamo due: cancello gli appartamenti della struttura, poi la
    // struttura.
    // Se la seconda fallisce, la prima viene annullata (il database torna com'era).
    // È anche OBBLIGATORIA per i metodi deleteBy... creati dal nome (es.
    // deleteByStrutturaId).

    @Transactional
    public void deleteById(Integer id) {
        Struttura struttura = strutturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Struttura con id " + id + " non trovata"));
        appartamentoRepository.deleteByStrutturaId(id);
        strutturaRepository.delete(struttura);
    }

    // Cancella la struttura con il nome indicato, insieme ai suoi appartamenti
    // (punto 3d)
    @Transactional
    public void deleteByNome(String nome) {
        Struttura struttura = strutturaRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Struttura con nome " + nome + " non trovata"));
        appartamentoRepository.deleteByStrutturaId(struttura.getId());
        strutturaRepository.delete(struttura);
    }

}
