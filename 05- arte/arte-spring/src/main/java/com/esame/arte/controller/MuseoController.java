package com.esame.arte.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.esame.arte.dto.MuseoDTO;
import com.esame.arte.dto.MuseoForm;
import com.esame.arte.service.MuseoService;

@RestController
@RequestMapping("/musei")
public class MuseoController {

    @Autowired
    private MuseoService MuseoService;

    @GetMapping
    public List<MuseoDTO> getAll() {
        return MuseoService.findAll();
    }

    @GetMapping("/{id}")
    public MuseoDTO getById(@PathVariable Integer id) {
        return MuseoService.findById(id);
    }

    @GetMapping("/fascia/{fascia}")
    public List<MuseoDTO> findByFascia(@PathVariable Integer fascia) {
        return MuseoService.findByFascia(fascia);
    }

    @PostMapping 
    public void addMuseo(@RequestBody MuseoForm MuseoForm) {
        MuseoService.addMuseo(MuseoForm);
    }

    @PutMapping("/{id}")
    public void updateMuseo(@PathVariable Integer id, @RequestBody MuseoForm MuseoForm) {
        MuseoService.updateMuseo(id, MuseoForm);
    }

    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id) {
        MuseoService.deleteById(id);
    }


    
}
