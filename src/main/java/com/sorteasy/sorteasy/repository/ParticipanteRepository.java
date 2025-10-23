package com.sorteasy.sorteasy.repository;

import com.sorteasy.sorteasy.dto.ParticipanteDTO;
import com.sorteasy.sorteasy.entity.Participante;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ParticipanteRepository extends JpaRepository<Participante, Long> {

    @Query("SELECT p FROM Participante p WHERE p.sorteio.id = :sorteioId")
    ParticipanteDTO findBySorteio(Long sorteioId);

    void deletarById(Long id);

    List<Participante> listarPorSorteio(Long id);

}
