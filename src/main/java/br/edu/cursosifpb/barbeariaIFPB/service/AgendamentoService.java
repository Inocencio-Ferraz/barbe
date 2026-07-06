package br.edu.cursosifpb.barbeariaIFPB.service;

import br.edu.cursosifpb.barbeariaIFPB.model.*;
import br.edu.cursosifpb.barbeariaIFPB.repository.AgendamentoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalTime;
import java.util.List;

@Service
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final ClienteService clienteService;
    private final BarbeiroService barbeiroService;

    public AgendamentoService(
            AgendamentoRepository agendamentoRepository,
            ClienteService clienteService,
            BarbeiroService barbeiroService
    ) {
        this.agendamentoRepository = agendamentoRepository;
        this.clienteService = clienteService;
        this.barbeiroService = barbeiroService;
    }

    public Agendamento salvar(Agendamento agendamento) {

        validarServicos(agendamento);
        validarHoraInicio(agendamento);

        Cliente cliente = clienteService.buscarPorId(agendamento.getCliente().getId());
        Barbeiro barbeiro = barbeiroService.buscarPorId(agendamento.getBarbeiro().getId());

        agendamento.setCliente(cliente);
        agendamento.setBarbeiro(barbeiro);

        Integer duracaoTotal = calcularDuracaoTotal(agendamento.getServicos());
        Double valorTotal = calcularValorTotal(agendamento.getServicos());
        LocalTime horaFim = agendamento.getHoraInicio().plusMinutes(duracaoTotal);

        agendamento.setDuracaoTotal(duracaoTotal);
        agendamento.setValorTotal(valorTotal);
        agendamento.setHoraFim(horaFim);

        validarHorarioFuncionamento(agendamento);
        validarConflitoDeHorario(agendamento);

        return agendamentoRepository.save(agendamento);
    }

    public List<Agendamento> listarTodos() {
        return agendamentoRepository.findAll();
    }

    public Agendamento buscarPorId(Long id) {
        return agendamentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agendamento não encontrado"));
    }

    public void excluir(Long id) {
        agendamentoRepository.deleteById(id);
    }

    private Integer calcularDuracaoTotal(List<Servicos> servicos) {
        Integer total = 0;

        for (Servicos servico : servicos) {
            total += servico.getDuracao();
        }

        return total;
    }

    private Double calcularValorTotal(List<Servicos> servicos) {
        Double total = 0.0;

        for (Servicos servico : servicos) {
            total += servico.getValor();
        }

        return total;
    }

    private void validarServicos(Agendamento agendamento) {
        if (agendamento.getServicos() == null || agendamento.getServicos().isEmpty()) {
            throw new RuntimeException("O agendamento precisa ter pelo menos um serviço.");
        }
    }

    private void validarHoraInicio(Agendamento agendamento) {
        if (agendamento.getHoraInicio() == null) {
            throw new RuntimeException("A hora de início é obrigatória.");
        }

        if (agendamento.getDiaSemana() == null) {
            throw new RuntimeException("O dia da semana é obrigatório.");
        }

        if (agendamento.getCliente() == null || agendamento.getCliente().getId() == null) {
            throw new RuntimeException("Cliente obrigatório.");
        }

        if (agendamento.getBarbeiro() == null || agendamento.getBarbeiro().getId() == null) {
            throw new RuntimeException("Barbeiro obrigatório.");
        }
    }

    private void validarHorarioFuncionamento(Agendamento agendamento) {
        LocalTime abertura = LocalTime.of(9, 0);
        LocalTime fechamento = LocalTime.of(17, 0);

        if (agendamento.getHoraInicio().isBefore(abertura)) {
            throw new RuntimeException("A barbearia abre somente às 09:00.");
        }

        if (agendamento.getHoraFim().isAfter(fechamento)) {
            throw new RuntimeException("O agendamento não pode ultrapassar 17:00.");
        }
    }

    private void validarConflitoDeHorario(Agendamento novoAgendamento) {

        List<Agendamento> agendamentosDoDia =
                agendamentoRepository.findByBarbeiroAndDiaSemana(
                        novoAgendamento.getBarbeiro(),
                        novoAgendamento.getDiaSemana()
                );

        for (Agendamento agendamentoExistente : agendamentosDoDia) {

            boolean existeConflito =
                    novoAgendamento.getHoraInicio().isBefore(agendamentoExistente.getHoraFim())
                            &&
                            novoAgendamento.getHoraFim().isAfter(agendamentoExistente.getHoraInicio());

            if (existeConflito) {
                throw new RuntimeException("Horário indisponível para este barbeiro.");
            }
        }
    }
}