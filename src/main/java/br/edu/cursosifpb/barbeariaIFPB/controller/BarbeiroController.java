package br.edu.cursosifpb.barbeariaIFPB.controller;

import br.edu.cursosifpb.barbeariaIFPB.model.Barbeiro;
import br.edu.cursosifpb.barbeariaIFPB.service.BarbeiroService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/barbeiros")
public class BarbeiroController {

    private final BarbeiroService barbeiroService;

    public BarbeiroController(BarbeiroService barbeiroService) {
        this.barbeiroService = barbeiroService;
    }

    @PostMapping
    public Barbeiro salvar(@RequestBody Barbeiro barbeiro) {
        return barbeiroService.salvar(barbeiro);
    }

    @GetMapping
    public List<Barbeiro> listarTodos() {
        return barbeiroService.listarTodos();
    }

    @GetMapping("/{id}")
    public Barbeiro buscarPorId(@PathVariable Long id) {
        return barbeiroService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        barbeiroService.excluir(id);
    }
}