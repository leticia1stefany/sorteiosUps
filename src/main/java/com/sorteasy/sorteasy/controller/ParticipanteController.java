package com.sorteasy.sorteasy.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sorteasy.sorteasy.dto.ParticipanteDTO;
import com.sorteasy.sorteasy.service.ParticipanteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/participantes")
public class ParticipanteController {

    @Autowired
    private ParticipanteService service;

    @PostMapping
    public ParticipanteDTO cadastrar(@RequestBody @Valid ParticipanteDTO p) {
        return service.cadastrar(p);
    }

    @GetMapping("/sorteio/{id}")
    public List<ParticipanteDTO> listarPorSorteio(@PathVariable Long id) {
        return service.listarPorSorteio(id);
    }

}
