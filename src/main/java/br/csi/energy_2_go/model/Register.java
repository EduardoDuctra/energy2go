package br.csi.energy_2_go.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Register {
    private LocalDateTime entryDate; //o horario que vai entrar no carregamento
    private LocalDateTime completedChargedDate; //o horario que vai termianr no carregamento
    private Double percentage; //porcentagem ao conectar

}
