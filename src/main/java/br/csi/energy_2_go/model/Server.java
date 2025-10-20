package br.csi.energy_2_go.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
public class Server {
    private String status; //indica se a estacao foi aceita ou nao
    private LocalDateTime currentTime; //data e hr da sincronizacao
    private Integer meterValueInterval; //intervalo de envio do meterValue


    private List<BSS> bssList;
    private Double injectedBss;

}
