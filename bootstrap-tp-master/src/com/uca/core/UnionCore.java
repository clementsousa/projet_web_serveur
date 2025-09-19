package com.uca.core;

import com.uca.dao.UnionDAO;
import com.uca.entity.UnionEntity;

import java.util.ArrayList;
import java.util.Map;


public class UnionCore {

    public static ArrayList<UnionEntity> getAllUnions() {
        return new UnionDAO().getAllUnions();
    }

    public static UnionEntity getUnionFromBuilding(int n){
        return new UnionDAO().getUnionFromBuilding(n);
    }
    public static void createUnionForBuilding(Map<String,String[]> parametre,String id){
        new UnionDAO().createUnionForBuilding(parametre,id);
    }

    public static void updateUnion(Map<String,String[]> parametre,String id){
        new UnionDAO().updateUnion(parametre,id);
    }


}
