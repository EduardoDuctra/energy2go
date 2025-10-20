package br.csi.energy_2_go.model;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class Batery {
    private String serieNumber;
    private String model;
    private String vendor;
    private Double maxCapacity;
    private Double chargePercentage;
    private boolean chargeStatus;
    private List<User> users;

}
