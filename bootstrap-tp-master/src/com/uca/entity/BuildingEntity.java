package com.uca.entity;

public class BuildingEntity {
    private int idBuilding;
    private String name;
    private String address;

    public BuildingEntity() {
        //Ignored !
    }
    public int getIdBuilding() {
        return idBuilding;
    }
    public void setIdBuilding(int idBuilding) {
        this.idBuilding = idBuilding;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }

}