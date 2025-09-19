package com.uca.entity;

import com.uca.entity.FlatEntity;

public class PeopleEntity {
    private int idFlat;
    private int idPeople;
    private String lastName;
    private String firstName;
    private String phoneNum;
    private Boolean isRenter;

    public int getIdFlat() {
        return idFlat;
    }
    public void setIdFlat(int idFlat) {
        this.idFlat = idFlat;
    }
    public int getIdPeople() {
        return idPeople;
    }
    public void setIdPeople(int idPeople) {
        this.idPeople = idPeople;
    }
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
    public String getPhoneNum() {
        return phoneNum;
    }
    public void setPhoneNum(String phoneNum) {
        this.phoneNum = phoneNum;
    }
    public Boolean getIsRenter() {
        return isRenter;
    }
    public void setIsRenter(Boolean isRenter) {
        this.isRenter = isRenter;
    }
    

}
