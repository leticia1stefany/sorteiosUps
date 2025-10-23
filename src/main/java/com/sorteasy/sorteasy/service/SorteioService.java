package com.sorteasy.sorteasy.service;

import java.util.List;
import java.util.Random;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sorteasy.sorteasy.dto.ParticipanteDTO;
import com.sorteasy.sorteasy.dto.SorteioDTO;
import com.sorteasy.sorteasy.entity.Participante;
import com.sorteasy.sorteasy.entity.Sorteio;
import com.sorteasy.sorteasy.repository.SorteioRepository;

@Service
public class SorteioService {

    @Autowired
    private SorteioRepository repository;


    @Autowired
    private ParticipanteService participanteService;


    public ParticipanteDTO realizarSorteio(Long id) {
        Sorteio sorteio = repository.findById(id).orElseThrow();

        List<Participante> participantes = repository.getParticipantes(id);

        if (participantes.size() < 2) {
            throw new IllegalStateException("Não há participantes suficientes para realizar o sorteio.");
        }

        Random random = new Random();
        int vencedorIndex = random.nextInt(participantes.size());
        Participante vencedor = participantes.get(vencedorIndex);

        sorteio.setEncerrado(true);
        sorteio.setVencedor(vencedor);
        repository.save(sorteio);

        return participanteService.toDTO(vencedor);
    }

    public SorteioDTO criar(SorteioDTO sorteioDTO) {
        Sorteio sorteio = toEntity(sorteioDTO);

        sorteio.setEncerrado(false);

        repository.save(sorteio);
        return toDto(sorteio);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public SorteioDTO buscar(Long id) {
        Sorteio sorteio = repository.findById(id).orElseThrow();

        return toDto(sorteio);
    }

    public List<SorteioDTO> listar() {
        List<Sorteio> sorteios = repository.findAll();

        return sorteios.stream()
                .map(this::toDto)
                .toList();
    }

    private SorteioDTO toDto(Sorteio sorteio) {
        SorteioDTO dto = new SorteioDTO();
        BeanUtils.copyProperties(sorteio, dto);

        return dto;
    }

    private Sorteio toEntity(SorteioDTO dto) {
        Sorteio sorteio = new Sorteio();
        BeanUtils.copyProperties(dto, sorteio);
        return sorteio;
    }

    public List<SorteioDTO> listarPorSorteio(Long id) {
        return service.listarPorSorteio(id);
    }

    public List sorteiosAtivos() {
        List<Sorteio> sorteiosAtivos = repository.findAtivoSorteios();
        return sorteiosAtivos.stream()
                .map(this::toDto)
                .toList();
    }

}
