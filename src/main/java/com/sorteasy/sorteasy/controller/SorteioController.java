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
import com.sorteasy.sorteasy.dto.SorteioDTO;
import com.sorteasy.sorteasy.repository.SorteioRepository;
import com.sorteasy.sorteasy.service.SorteioService;
import jakarta.validation.Valid;


@RestController
@RequestMapping("/sorteios")
public class SorteioController {

    @Autowired
    private SorteioService service;

    @Autowired
    private SorteioRepository SorteioRepository;

    @GetMapping
    public List<SorteioDTO> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public SorteioDTO buscar(@PathVariable Long id) {
        return service.buscar(id);
    }

    @PostMapping
    public SorteioDTO criar(@RequestBody @Valid SorteioDTO sorteio) {
        return service.criar(sorteio);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/realizar")
    public ParticipanteDTO realizar(@PathVariable Long id) {
        ParticipanteDTO participante = service.realizarSorteio(id);
        return participante;
    }

    @GetMapping("/sorteio/{id}")
    public List<SorteioDTO> listarPorSorteio(@PathVariable Long id) {
        return service.listarPorSorteio(id);
    
    }

    @GetMapping("/sorteios/vencedores")
    public ParticipanteDTO vencedor(@PathVariable Long id) {
        ParticipanteDTO participante = service.realizarSorteio(id);
        return participante;

    }

    @GetMapping("/sorteios/ativos")
    public List<SorteioDTO> sorteiosAtivos (){ 
        return service.sorteiosAtivos();
    }

    
}

