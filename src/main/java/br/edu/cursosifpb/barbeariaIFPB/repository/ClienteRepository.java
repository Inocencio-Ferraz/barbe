package br.edu.cursosifpb.barbeariaIFPB.repository;

import br.edu.cursosifpb.barbeariaIFPB.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}