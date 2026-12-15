package com.esame.vacanze.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.esame.vacanze.entity.Struttura;
import com.esame.vacanze.repository.AppartamentoRepository;
import com.esame.vacanze.repository.StrutturaRepository;

// VERSIONE SEMPLICE: niente DTO, niente Form, niente Mapper.
// Il service lavora direttamente con l'entità Struttura.
@Service
public class StrutturaService {

    @Autowired
    private StrutturaRepository strutturaRepository;

    @Autowired
    private AppartamentoRepository appartamentoRepository;

    // Restituisce tutte le strutture (punto 3e)
    public List<Struttura> findAll() {
        return strutturaRepository.findAll();
    }

    // Restituisce la struttura con l'id indicato, o errore se non esiste
    public Struttura findById(Integer id) {
        return strutturaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Struttura con id " + id + " non trovata"));
    }

    // Restituisce le strutture della fascia indicata (punto 3b)
    public List<Struttura> findByFascia(Integer fascia) {
        return strutturaRepository.findByFascia(fascia);
    }

    // Inserisce una nuova struttura (punto 3a)
    public Struttura add(Struttura struttura) {
        return strutturaRepository.save(struttura);
    }

    // Modifica tutti i dati della struttura con l'id indicato (PUT)
    // RICORDA: si modifica quella trovata nel database, poi save
    public Struttura update(Integer id, Struttura nuoviDati) {
        Struttura struttura = findById(id);
        struttura.setNome(nuoviDati.getNome());
        struttura.setLocalita(nuoviDati.getLocalita());
        struttura.setTipo(nuoviDati.getTipo());
        struttura.setFascia(nuoviDati.getFascia());
        struttura.setServizi(nuoviDati.getServizi());
        return strutturaRepository.save(struttura);
    }

    // Aggiorna solo la fascia della struttura con il nome indicato (punto 3c, PATCH)
    public Struttura updateFasciaByNome(String nome, Integer fascia) {
        Struttura struttura = strutturaRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Struttura con nome " + nome + " non trovata"));
        if (fascia < 1 || fascia > 5) {
            throw new RuntimeException("La fascia deve essere tra 1 e 5");
        }
        struttura.setFascia(fascia);
        return strutturaRepository.save(struttura);
    }

    // Cancella la struttura con l'id indicato, insieme ai suoi appartamenti
    // @Transactional: le due cancellazioni avvengono "tutte o nessuna";
    // è anche obbligatoria per i metodi deleteBy... creati dal nome
    @Transactional
    public void deleteById(Integer id) {
        Struttura struttura = findById(id);
        appartamentoRepository.deleteByStrutturaId(struttura.getId()); // prima gli appartamenti...
        strutturaRepository.delete(struttura);                          // ...poi la struttura
    }

    // Cancella la struttura con il nome indicato, insieme ai suoi appartamenti (punto 3d)
    @Transactional
    public void deleteByNome(String nome) {
        Struttura struttura = strutturaRepository.findByNome(nome)
                .orElseThrow(() -> new RuntimeException("Struttura con nome " + nome + " non trovata"));
        appartamentoRepository.deleteByStrutturaId(struttura.getId());
        strutturaRepository.delete(struttura);
    }
}
