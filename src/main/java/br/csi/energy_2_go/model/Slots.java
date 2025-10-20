package br.csi.energy_2_go.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Slots {
    private String id;
    private String model;
    private String vendor;
    private Batery bateryActual;
    private boolean availability;
    private boolean chargeCompleted;
    private boolean unclockBatery;
    private List<Batery> bateryList;
}
