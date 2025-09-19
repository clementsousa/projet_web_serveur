package com.uca.core;

import com.uca.dao.BuildingDAO;
import com.uca.entity.BuildingEntity;

import java.util.Map;
import java.util.ArrayList;

public class BuildingCore {
    public static ArrayList<BuildingEntity> getAllBuildings() {
        return new BuildingDAO().getAllBuildings();
    }
    public static BuildingEntity getInfoBuilding(int n) {
        return new BuildingDAO().getInfoBuilding(n);
    }
    
    
    public static Map<String, Float[]> getStatsPerBuilding(){
        return new BuildingDAO().getStatsPerBuilding();
    }

    public static void createBuilding(Map<String,String[]> params){
        new BuildingDAO().createBuilding(params);
    }

    public static void deleteBuilding(String id){
        new BuildingDAO().deleteBuilding(id);
    }

    public static void updateBuilding(Map<String,String[]> parametre,String id){
        new BuildingDAO().updateBuilding(parametre,id);
    }
}
