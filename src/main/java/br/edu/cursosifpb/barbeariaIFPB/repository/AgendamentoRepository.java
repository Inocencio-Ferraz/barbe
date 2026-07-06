package br.edu.cursosifpb.barbeariaIFPB.repository;

import br.edu.cursosifpb.barbeariaIFPB.model.Agendamento;
import br.edu.cursosifpb.barbeariaIFPB.model.Barbeiro;
import br.edu.cursosifpb.barbeariaIFPB.model.DiaSemana;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositório responsável pelo acesso aos dados da entidade Agendamento.
 *
 * Disponibiliza consultas prontas do Spring Data JPA e consultas
 * personalizadas utilizadas pelas regras de negócio.
 */
@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    /**
     * Busca todos os agendamentos de um barbeiro em um determinado dia.
     *
     * @param barbeiro barbeiro responsável pelo atendimento.
     * @param diaSemana dia da semana.
     * @return lista de agendamentos.
     */
    List<Agendamento> findByBarbeiroAndDiaSemana(Barbeiro barbeiro, DiaSemana diaSemana);

    /**
     * Busca todos os agendamentos de um cliente.
     *
     * @param clienteId identificador do cliente.
     * @return lista de agendamentos.
     */
    List<Agendamento> findByClienteId(Long clienteId);

    /**
     * Busca todos os agendamentos de um barbeiro.
     *
     * @param barbeiroId identificador do barbeiro.
     * @return lista de agendamentos.
     */
    List<Agendamento> findByBarbeiroId(Long barbeiroId);

}