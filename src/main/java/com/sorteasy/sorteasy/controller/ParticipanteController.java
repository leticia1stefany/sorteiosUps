package com.sorteasy.sorteasy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sorteasy.sorteasy.dto.ParticipanteDTO;
import com.sorteasy.sorteasy.service.ParticipanteService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/participantes")
public class ParticipanteController {

    @Autowired
    private ParticipanteService service;

    @PostMapping
    public ParticipanteDTO cadastrar(@RequestBody @Valid ParticipanteDTO p) {
        return service.cadastrar(p);
    }

    @DeleteMapping("/participantes/{id}")
    public ResponseEntity<Void> deletarParticipante(@PathVariable Long id) {
        service.deletarById(id);
        return ResponseEntity.noContent().build();
    }
}
