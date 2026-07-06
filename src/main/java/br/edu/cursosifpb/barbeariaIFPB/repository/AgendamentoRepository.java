package br.edu.cursosifpb.barbeariaIFPB.repository;

import br.edu.cursosifpb.barbeariaIFPB.model.Agendamento;
import br.edu.cursosifpb.barbeariaIFPB.model.Barbeiro;
import br.edu.cursosifpb.barbeariaIFPB.model.DiaSemana;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    List<Agendamento> findByBarbeiroAndDiaSemana(Barbeiro barbeiro, DiaSemana diaSemana);

    List<Agendamento> findByClienteId(Long clienteId);

    List<Agendamento> findByBarbeiroId(Long barbeiroId);
}