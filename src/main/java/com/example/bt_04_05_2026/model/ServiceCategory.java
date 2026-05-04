package com.example.bt_04_05_2026.model;

public class ServiceCategory {
    private int id;
    private String name;
    private String baseFare;
    public ServiceCategory() {

    }

    public ServiceCategory(int id, String name, String baseFare) {
        this.id = id;
        this.name = name;
        this.baseFare = baseFare;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBaseFare() {
        return baseFare;
    }

    public void setBaseFare(String baseFare) {
        this.baseFare = baseFare;
    }
}
