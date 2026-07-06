package br.edu.cursosifpb.barbeariaIFPB.controller;

import br.edu.cursosifpb.barbeariaIFPB.model.Barbeiro;
import br.edu.cursosifpb.barbeariaIFPB.service.BarbeiroService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/barbeiros")
@Tag(
        name = "Barbeiros",
        description = "Endpoints responsáveis pelo gerenciamento dos barbeiros da barbearia."
)
public class BarbeiroController {

    private final BarbeiroService barbeiroService;

    public BarbeiroController(BarbeiroService barbeiroService) {
        this.barbeiroService = barbeiroService;
    }

    @Operation(
            summary = "Cadastrar barbeiro",
            description = "Realiza o cadastro de um novo barbeiro."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Barbeiro cadastrado com sucesso."),
            @ApiResponse(responseCode = "400", description = "Dados inválidos.")
    })
    @PostMapping
    public Barbeiro salvar(@RequestBody Barbeiro barbeiro) {
        return barbeiroService.salvar(barbeiro);
    }

    @Operation(
            summary = "Listar barbeiros",
            description = "Retorna todos os barbeiros cadastrados."
    )
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso.")
    @GetMapping
    public List<Barbeiro> listarTodos() {
        return barbeiroService.listarTodos();
    }

    @Operation(
            summary = "Buscar barbeiro por ID",
            description = "Retorna um barbeiro específico pelo seu identificador."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Barbeiro encontrado."),
            @ApiResponse(responseCode = "404", description = "Barbeiro não encontrado.")
    })
    @GetMapping("/{id}")
    public Barbeiro buscarPorId(@PathVariable Long id) {
        return barbeiroService.buscarPorId(id);
    }

    @Operation(
            summary = "Excluir barbeiro",
            description = "Remove um barbeiro do sistema."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Barbeiro removido com sucesso."),
            @ApiResponse(responseCode = "404", description = "Barbeiro não encontrado.")
    })
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        barbeiroService.excluir(id);
    }
}