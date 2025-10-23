package com.sorteasy.sorteasy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.sorteasy.sorteasy.entity.Participante;
import com.sorteasy.sorteasy.entity.Sorteio;

@Repository
public interface SorteioRepository extends JpaRepository<Sorteio, Long> {

        @Query("SELECT p FROM Participante p WHERE p.sorteio.id = :sorteioId")
        List<Participante> getParticipantes(Long sorteioId);

        @Query("SELECT s FROM Sorteio s WHERE s.encerrado = false")
        List<Sorteio> findAtivoSorteios();
}
