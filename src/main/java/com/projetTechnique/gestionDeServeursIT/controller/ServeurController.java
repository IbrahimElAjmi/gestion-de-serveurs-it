package com.projetTechnique.gestionDeServeursIT.controller;


import com.projetTechnique.gestionDeServeursIT.model.Serveur;
import com.projetTechnique.gestionDeServeursIT.service.ServeurService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/serveur")
public class ServeurController {
    private final ServeurService serveurService;
    public ServeurController( ServeurService serveurService) {
        this.serveurService = serveurService;
    }


    @GetMapping()
    public List<Serveur> findAll() {
        return serveurService.findAll();
    }
    @GetMapping("/{id}")
    public Serveur findById(@PathVariable Long id) {
        return serveurService.findById(id);
    }
    //@Valid pour que l addrs IP soit valide
    @PostMapping("/insert")
    public ResponseEntity<Serveur> save(@Valid @RequestBody Serveur serveur) {

        return ResponseEntity.status(HttpStatus.CREATED).body(serveurService.save(serveur));
    }
    @PutMapping("/update/{id}")
    public ResponseEntity<Serveur> update(@PathVariable Long id, @RequestBody Serveur serveur) {

        return ResponseEntity.ok(serveurService.update(id,serveur));
    }
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        serveurService.deleteById(id);
    }
    @GetMapping("/findGreater64")
    public List<Serveur> findAllByRamGreaterThan64() {
        return serveurService.findByRamGoGreaterThan(64);
    }
    @GetMapping("/findGreater/{ram}")
    public List<Serveur> findAllByRamGreaterThan(@PathVariable int ram) {
        return serveurService.findByRamGoGreaterThan(ram);
    }
    @GetMapping("/findLess/{ram}")
    public List<Serveur> findByRamLessThan(@PathVariable int ram) {
        return serveurService.findByRamGoLessThan(ram);
    }
    @PostMapping("/auth")
    public String login(@RequestParam String adresseIp, @RequestParam String modeDePasseAdmin) {
        return serveurService.AuthentificationDeAdmin(adresseIp, modeDePasseAdmin);
    }
    @GetMapping("/findBySegment/{segment}")
    public List<Serveur> findBySegment(@PathVariable String segment) {
        return serveurService.findByAdresseIPContaining(segment);
    }
    @GetMapping("/findAllByOrderAsc")
    public List<Serveur> findAllByOrderByPrixLocationAsc() {
        return serveurService.findAllByOrderByPrixLocationAsc();
    }
    @GetMapping("/findAllByOrderDesc")
    public List<Serveur> findAllByOrderByPrixLocationDesc() {
        return serveurService.findAllByOrderByPrixLocationDesc();
    }
    @GetMapping("/sumRam")
    public String sumRam() {
        return serveurService.calculerRamTotal();
    }

}

