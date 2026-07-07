package br.edu.cursosifpb.barbeariaIFPB.controller;

import br.edu.cursosifpb.barbeariaIFPB.model.Agendamento;
import br.edu.cursosifpb.barbeariaIFPB.service.AgendamentoService;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    public AgendamentoController(AgendamentoService agendamentoService) {
        this.agendamentoService = agendamentoService;
    }

    @Operation(summary = "Cadastrar agendamento")
    @PostMapping
    public Agendamento salvar(@RequestBody Agendamento agendamento) {
        return agendamentoService.salvar(agendamento);
    }

    @Operation(summary = "Listar agendamentos")
    @GetMapping
    public List<Agendamento> listarTodos() {
        return agendamentoService.listarTodos();
    }

    @Operation(summary = "Buscar agendamento por ID")
    @GetMapping("/{id}")
    public Agendamento buscarPorId(@PathVariable Long id) {
        return agendamentoService.buscarPorId(id);
    }

    @Operation(summary = "Excluir agendamento")
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        agendamentoService.excluir(id);
    }
}