package com.uca.core;

import com.uca.dao.FlatDAO;
import com.uca.entity.FlatEntity;

import java.util.ArrayList;
import java.util.Map;

public class FlatCore {

    public static ArrayList<FlatEntity> getAllFlats() {
        return new FlatDAO().getAllFlats();
    }

    public static ArrayList<FlatEntity> getFlatsFromBuilding(int n){
        return new FlatDAO().getFlatsFromBuilding(n);
    }

    public static FlatEntity getInfoFlat(int n){
        return new FlatDAO().getInfoFlat(n);
    }

    public static void createFlatForBuilding(Map<String,String[]> parametre,String id){
        new FlatDAO().createFlatForBuilding(parametre,id);
    }

    public static void deleteFlat(String id){
        new FlatDAO().deleteFlat(id);
    }

    public static void updateFlat(Map<String,String[]> parametre,String id){
        new FlatDAO().updateFlat(parametre,id);
    }
}
