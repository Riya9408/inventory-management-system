package com.inventory;

import javax.persistence.*;

@Entity
@Table(name = "raw_materials")
public class RawMaterialEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private double ordering_cost;
    private double carrying_cost;
    private double shortage_cost;
    private double demand;

    // getters & setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getOrdering_cost() { return ordering_cost; }
    public void setOrdering_cost(double ordering_cost) { this.ordering_cost = ordering_cost; }

    public double getCarrying_cost() { return carrying_cost; }
    public void setCarrying_cost(double carrying_cost) { this.carrying_cost = carrying_cost; }

    public double getShortage_cost() { return shortage_cost; }
    public void setShortage_cost(double shortage_cost) { this.shortage_cost = shortage_cost; }

    public double getDemand() { return demand; }
    public void setDemand(double demand) { this.demand = demand; }
}