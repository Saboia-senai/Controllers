package com.example.atividadepet.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.atividadepet.entity.Vacinacao;
import com.example.atividadepet.service.VacinacaoService;

@RestController
@RequestMapping("/vacinacao")

public class VacinacaoController {

    private final VacinacaoService vacinacaoService;

    public VacinacaoController(VacinacaoService vacinacaoService) {
        this.vacinacaoService = vacinacaoService;
    }

    @GetMapping("/")
    public ResponseEntity<List<Vacinacao>> getAllVacinacao() {
        List<Vacinacao> vacinacoes = vacinacaoService.getAllVacinacao();
        return ResponseEntity.ok(vacinacoes);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vacinacao> getVacinacaoById(@PathVariable Long id) {
        Vacinacao vacinacao = vacinacaoService.getVacinacaoById(id);
        if (vacinacao != null) {
            return ResponseEntity.ok(vacinacao);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping("/")
    public ResponseEntity<Vacinacao> criaVacinacao(@RequestBody Vacinacao vacinacao) {
        Vacinacao criarVacinacao = vacinacaoService.salvarVacinacao(vacinacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(criarVacinacao);
    }

    @PutMapping("/")
    public ResponseEntity<Vacinacao> alterarVacinacao(@PathVariable Long id,
            @RequestBody Vacinacao vacinacao) {
        Vacinacao alterarVacinacao = vacinacaoService.alterarVacinacao(id, vacinacao);
        if (alterarVacinacao != null) {
            return ResponseEntity.ok(alterarVacinacao);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/")
    public ResponseEntity<String> deleteVacinacao(@PathVariable Long id) {
        boolean deleted = vacinacaoService.deletarVacinacao(id);
        if (deleted) {
            return ResponseEntity.ok().body("Vacinação apagada com Sucesso!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}