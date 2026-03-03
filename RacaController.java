package com.example.atividadepet.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.atividadepet.entity.Raca;
import com.example.atividadepet.service.RacaService;

@RestController
@RequestMapping("/raca")

public class RacaController {

    private final RacaService racaService;

    public RacaController(RacaService racaService) {
        this.racaService = racaService;
    }

    @GetMapping("/")
    public ResponseEntity<List<Raca>> getAllRaca() {
        List<Raca> racas = racaService.getAllRaca();
        return ResponseEntity.ok(racas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Raca> getRacaById(@PathVariable Long id) {
        Raca raca = racaService.getRacaById(id);
        if (raca != null) {
            return ResponseEntity.ok(raca);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/")
    public ResponseEntity<Raca> criaRaca(@RequestBody Raca raca) {
        Raca criarRaca = racaService.salvarRaca(raca);
        return ResponseEntity.status(HttpStatus.CREATED).body(criarRaca);
    }

    @PutMapping("/")
    public ResponseEntity<Raca> alterarRaca(@PathVariable Long id,
            @RequestBody Raca raca) {
        Raca alterarRaca = racaService.alterarRaca(id, raca);
        if (alterarRaca != null) {
            return ResponseEntity.ok(alterarRaca);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/")
    public ResponseEntity<String> deleteRaca(@PathVariable Long id) {
        boolean deleted = racaService.deletarRaca(id);
        if (deleted) {
            return ResponseEntity.ok().body("Raça apagada com Sucesso!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}