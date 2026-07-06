package br.edu.cursosifpb.barbeariaIFPB.repository;

import br.edu.cursosifpb.barbeariaIFPB.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório responsável pelas operações de persistência da entidade Cliente.
 */
@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}