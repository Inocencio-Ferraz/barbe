package br.edu.cursosifpb.barbeariaIFPB.repository;

import br.edu.cursosifpb.barbeariaIFPB.model.Barbeiro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório responsável pelas operações de persistência da entidade Barbeiro.
 */
@Repository
public interface BarbeiroRepository extends JpaRepository<Barbeiro, Long> {

}