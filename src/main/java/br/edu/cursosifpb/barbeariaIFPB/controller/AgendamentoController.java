package br.edu.cursosifpb.barbeariaIFPB.controller;

import br.edu.cursosifpb.barbeariaIFPB.model.Agendamento;
import br.edu.cursosifpb.barbeariaIFPB.service.AgendamentoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/agendamentos")
@Tag(
        name = "Agendamentos",
        description = "Endpoints responsáveis pelo gerenciamento dos agendamentos da barbearia."
)
public class AgendamentoController {

    private final AgendamentoService agendamentoService;

    public AgendamentoController(AgendamentoService agendamentoService) {
        this.agendamentoService = agendamentoService;
    }

    @Operation(
            summary = "Cadastrar agendamento",
            description = """
                    Realiza um novo agendamento para um cliente.

                    Regras de negócio:
                    • O barbeiro não pode possuir dois agendamentos no mesmo horário.
                    • O valor total é calculado automaticamente de acordo com os serviços escolhidos.
                    • A duração total é calculada automaticamente.
                    • O horário final é calculado automaticamente.
                    """
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agendamento realizado com sucesso."),
            @ApiResponse(responseCode = "400", description = "Horário indisponível ou dados inválidos.")
    })
    @PostMapping
    public Agendamento salvar(@RequestBody Agendamento agendamento) {
        return agendamentoService.salvar(agendamento);
    }

    @Operation(
            summary = "Listar agendamentos",
            description = "Retorna todos os agendamentos cadastrados."
    )
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso.")
    @GetMapping
    public List<Agendamento> listarTodos() {
        return agendamentoService.listarTodos();
    }

    @Operation(
            summary = "Buscar agendamento por ID",
            description = "Retorna um agendamento específico pelo seu identificador."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agendamento encontrado."),
            @ApiResponse(responseCode = "404", description = "Agendamento não encontrado.")
    })
    @GetMapping("/{id}")
    public Agendamento buscarPorId(@PathVariable Long id) {
        return agendamentoService.buscarPorId(id);
    }

    @Operation(
            summary = "Excluir agendamento",
            description = "Remove um agendamento existente."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agendamento removido com sucesso."),
            @ApiResponse(responseCode = "404", description = "Agendamento não encontrado.")
    })
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        agendamentoService.excluir(id);
    }

}