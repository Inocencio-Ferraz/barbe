package br.edu.cursosifpb.barbeariaIFPB.controller;

import br.edu.cursosifpb.barbeariaIFPB.model.Barbeiro;
import br.edu.cursosifpb.barbeariaIFPB.service.BarbeiroService;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

@RestController
@RequestMapping("/barbeiros")
public class BarbeiroController {

    private final BarbeiroService barbeiroService;

    public BarbeiroController(BarbeiroService barbeiroService) {
        this.barbeiroService = barbeiroService;
    }

    @Operation(summary = "Cadastrar barbeiro")
    @PostMapping
    public Barbeiro salvar(@RequestBody Barbeiro barbeiro) {
        return barbeiroService.salvar(barbeiro);
    }

    @Operation(summary = "Listar barbeiros")
    @GetMapping
    public List<Barbeiro> listarTodos() {
        return barbeiroService.listarTodos();
    }

    @Operation(summary = "Buscar barbeiro por ID")
    @GetMapping("/{id}")
    public Barbeiro buscarPorId(@PathVariable Long id) {
        return barbeiroService.buscarPorId(id);
    }

    @Operation(summary = "Excluir barbeiro")
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        barbeiroService.excluir(id);
    }
}