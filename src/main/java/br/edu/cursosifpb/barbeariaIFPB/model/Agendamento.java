package br.edu.cursosifpb.barbeariaIFPB.model;

import jakarta.persistence.*;
import java.time.LocalTime;
import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
@Schema(description = "Representa um agendamento de atendimento")
@Entity
@Table(name = "agendamentos")
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador único do agendamento")
    private Long id;

    @Schema(description = "Cliente do agendamento")
    @ManyToOne
    private Cliente cliente;

    @Schema(description = "Barbeiro responsável pelo atendimento")
    @ManyToOne
    private Barbeiro barbeiro;

    @Schema(description = "Dia da semana do atendimento")
    @Enumerated(EnumType.STRING)
    private DiaSemana diaSemana;

    @Schema(description = "Horário inicial do atendimento")
    private LocalTime horaInicio;

    @Schema(description = "Horário final calculado automaticamente")
    private LocalTime horaFim;

    @Schema(description = "Valor total calculado automaticamente")
    private Double valorTotal;

    @Schema(description = "Duração total calculada em minutos")
    private Integer duracaoTotal;

    @Schema(description = "Lista de serviços escolhidos")
    @ElementCollection
    @Enumerated(EnumType.STRING)
    private List<Servicos> servicos;

    public Agendamento() {
    }

    public Agendamento(Long id, Cliente cliente, Barbeiro barbeiro, DiaSemana diaSemana,
                       LocalTime horaInicio, LocalTime horaFim,
                       Double valorTotal, Integer duracaoTotal,
                       List<Servicos> servicos) {
        this.id = id;
        this.cliente = cliente;
        this.barbeiro = barbeiro;
        this.diaSemana = diaSemana;
        this.horaInicio = horaInicio;
        this.horaFim = horaFim;
        this.valorTotal = valorTotal;
        this.duracaoTotal = duracaoTotal;
        this.servicos = servicos;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Barbeiro getBarbeiro() {
        return barbeiro;
    }

    public void setBarbeiro(Barbeiro barbeiro) {
        this.barbeiro = barbeiro;
    }

    public DiaSemana getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(DiaSemana diaSemana) {
        this.diaSemana = diaSemana;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFim() {
        return horaFim;
    }

    public void setHoraFim(LocalTime horaFim) {
        this.horaFim = horaFim;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Integer getDuracaoTotal() {
        return duracaoTotal;
    }

    public void setDuracaoTotal(Integer duracaoTotal) {
        this.duracaoTotal = duracaoTotal;
    }

    public List<Servicos> getServicos() {
        return servicos;
    }

    public void setServicos(List<Servicos> servicos) {
        this.servicos = servicos;
    }
}

