package com.sorteasy.sorteasy.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.Repository;
import org.springframework.stereotype.Service;
import com.sorteasy.sorteasy.dto.ParticipanteDTO;
import com.sorteasy.sorteasy.entity.Participante;
import com.sorteasy.sorteasy.repository.ParticipanteRepository;

@Service
public class ParticipanteService {

    @Autowired
    private ParticipanteRepository repository;

    public ParticipanteDTO cadastrar(ParticipanteDTO p) {
        Participante participante = toEntity(p);
        participante = repository.save(participante);

        return toDTO(participante);
    }

    public List<ParticipanteDTO> listarPorSorteio(Long id) {
        List<Participante> participantes = repository.listarPorSorteio(id);

        return participantes.stream()
                .map(this::toDTO)
                .toList();
    }

    private Participante toEntity(ParticipanteDTO dto) {
        Participante participante = new Participante();
        BeanUtils.copyProperties(dto, participante);
        return participante;
    }

    public ParticipanteDTO toDTO(Participante participante) {
        ParticipanteDTO dto = new ParticipanteDTO();
        BeanUtils.copyProperties(participante, dto);
        return dto;
    }
    public void deletarById(Long id) {
        repository.deletarById(id);
    }

}
