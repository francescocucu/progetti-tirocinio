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

import com.esame.vacanze.dto.StrutturaDTO;
import com.esame.vacanze.dto.StrutturaForm;
import com.esame.vacanze.service.StrutturaService;

@RestController
@RequestMapping("/strutture")
public class StrutturaController {

    @Autowired
    private StrutturaService strutturaService;

    @GetMapping
    public List<StrutturaDTO> getAll() {
        return strutturaService.findAll();
    }

    @GetMapping("/{id}")
    public StrutturaDTO getById(@PathVariable Integer id) {
        return strutturaService.findById(id);
    }

    @GetMapping("/fascia/{fascia}")
    public List<StrutturaDTO> findByFascia(@PathVariable Integer fascia) {
        return strutturaService.findByFascia(fascia);
    }

    @PostMapping 
    public void addStruttura(@RequestBody StrutturaForm strutturaForm) {
        strutturaService.addStruttura(strutturaForm);
    }

    @PutMapping("/{id}")
    public void updateStruttura(@PathVariable Integer id, @RequestBody StrutturaForm strutturaForm) {
        strutturaService.updateStruttura(id, strutturaForm);
    }

    @PatchMapping("/nome/{nome}")
    public void updateFasciaByNome(@PathVariable String nome, @RequestParam Integer fascia) {
        strutturaService.updateFasciaByNome(nome, fascia);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
        strutturaService.deleteById(id);
    }

    @DeleteMapping("/nome/{nome}")
    public void deleteByNome(@PathVariable String nome) {
        strutturaService.deleteByNome(nome);
    }

    
}
