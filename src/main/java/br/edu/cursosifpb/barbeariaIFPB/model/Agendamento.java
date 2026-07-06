package br.edu.cursosifpb.barbeariaIFPB.model;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;

import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "agendamentos")
@Schema(
        name = "Agendamento",
        description = "Representa um agendamento realizado entre um cliente e um barbeiro."
)
public class Agendamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(
            description = "Identificador único do agendamento.",
            example = "1",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Long id;

    @ManyToOne
    @Schema(
            description = "Cliente que realizou o agendamento."
    )
    private Cliente cliente;

    @ManyToOne
    @Schema(
            description = "Barbeiro responsável pelo atendimento."
    )
    private Barbeiro barbeiro;

    @Enumerated(EnumType.STRING)
    @Schema(
            description = "Dia da semana em que ocorrerá o atendimento.",
            example = "SEGUNDA"
    )
    private DiaSemana diaSemana;

    @Schema(
            description = "Horário de início do atendimento.",
            example = "14:00"
    )
    private LocalTime horaInicio;

    @Schema(
            description = "Horário de término do atendimento. Calculado automaticamente pelo sistema.",
            example = "15:10",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private LocalTime horaFim;

    @Schema(
            description = "Valor total do atendimento. Calculado automaticamente conforme os serviços escolhidos.",
            example = "55.0",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Double valorTotal;

    @Schema(
            description = "Duração total do atendimento em minutos. Calculada automaticamente.",
            example = "70",
            accessMode = Schema.AccessMode.READ_ONLY
    )
    private Integer duracaoTotal;

    @ElementCollection
    @Enumerated(EnumType.STRING)
    @Schema(
            description = "Lista de serviços escolhidos para o atendimento.",
            example = "[\"CORTE\",\"BARBA\",\"SOBRANCELHA\"]"
    )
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