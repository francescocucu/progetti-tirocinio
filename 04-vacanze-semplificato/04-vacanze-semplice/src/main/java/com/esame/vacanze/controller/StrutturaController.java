package com.esame.vacanze.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.esame.vacanze.entity.Struttura;
import com.esame.vacanze.service.StrutturaService;

// RICORDA: ogni metodo ha la sua annotazione (@GetMapping, @PostMapping...),
// altrimenti Postman non lo trova.
@RestController
@RequestMapping("/strutture")
public class StrutturaController {

    @Autowired
    private StrutturaService strutturaService;

    // GET /strutture  -> tutte le strutture (3e)
    @GetMapping
    public List<Struttura> findAll() {
        return strutturaService.findAll();
    }

    // GET /strutture/5  -> una struttura per id
    @GetMapping("/{id}")
    public Struttura findById(@PathVariable Integer id) {
        return strutturaService.findById(id);
    }

    // GET /strutture/fascia/3  -> strutture per fascia (3b)
    @GetMapping("/fascia/{fascia}")
    public List<Struttura> findByFascia(@PathVariable Integer fascia) {
        return strutturaService.findByFascia(fascia);
    }

    // POST /strutture  + JSON nel Body  -> inserimento (3a)
    @PostMapping
    public Struttura add(@RequestBody Struttura struttura) {
        return strutturaService.add(struttura);
    }

    // PUT /strutture/5  + JSON nel Body  -> modifica completa
    @PutMapping("/{id}")
    public Struttura update(@PathVariable Integer id, @RequestBody Struttura struttura) {
        return strutturaService.update(id, struttura);
    }

    // PATCH /strutture/nome/Giumenta Pezzata?fascia=5  -> cambia solo la fascia (3c)
    // @PathVariable = valore DENTRO l'indirizzo, @RequestParam = valore DOPO il ?
    @PatchMapping("/nome/{nome}")
    public Struttura updateFasciaByNome(@PathVariable String nome, @RequestParam Integer fascia) {
        return strutturaService.updateFasciaByNome(nome, fascia);
    }

    // DELETE /strutture/5  -> cancellazione per id
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
        strutturaService.deleteById(id);
    }

    // DELETE /strutture/nome/Giumenta Pezzata  -> cancellazione per nome (3d)
    @DeleteMapping("/nome/{nome}")
    public void deleteByNome(@PathVariable String nome) {
        strutturaService.deleteByNome(nome);
    }
}
