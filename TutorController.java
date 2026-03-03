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

import com.example.atividadepet.entity.Tutor;
import com.example.atividadepet.service.TutorService;

@RestController
@RequestMapping("/tutor")

public class TutorController {

    private final TutorService tutorService;

    public TutorController(TutorService tutorService) {
        this.tutorService = tutorService;
    }

    @GetMapping("/")
    public ResponseEntity<List<Tutor>> getAllTutor() {
        List<Tutor> tutores = tutorService.getAllTutor();
        return ResponseEntity.ok(tutores);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tutor> getTutorById(@PathVariable Long id) {
        Tutor tutor = tutorService.getTutorById(id);
        if (tutor != null) {
            return ResponseEntity.ok(tutor);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/")
    public ResponseEntity<Tutor> criaTutor(@RequestBody Tutor tutor) {
        Tutor criarTutor = tutorService.salvarTutor(tutor);
        return ResponseEntity.status(HttpStatus.CREATED).body(criarTutor);
    }

    @PutMapping("/")
    public ResponseEntity<Tutor> alterarTutor(@PathVariable Long id,
            @RequestBody Tutor tutor) {
        Tutor alterarTutor = tutorService.alterarTutor(id, tutor);
        if (alterarTutor != null) {
            return ResponseEntity.ok(alterarTutor);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/")
    public ResponseEntity<String> deleteTutor(@PathVariable Long id) {
        boolean deleted = tutorService.deletarTutor(id);
        if (deleted) {
            return ResponseEntity.ok().body("Tutor apagado com Sucesso!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}