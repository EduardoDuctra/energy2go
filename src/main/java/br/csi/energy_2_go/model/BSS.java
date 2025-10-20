package br.csi.energy_2_go.model;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BSS {
    private String serieNumber;
    private String model;
    private String vendor;
    private String firmwareVersion;
    private Double power;
    private String stationStatus;
    private Double injected; //injetada na rede
    private Double received; //recebida da rede
    private List<Slots> slots;

}
