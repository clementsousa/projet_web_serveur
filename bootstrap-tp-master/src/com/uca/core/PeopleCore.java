package com.uca.core;

import com.uca.dao.PeopleDAO;
import com.uca.entity.PeopleEntity;

import java.util.ArrayList;
import java.util.Map;


public class PeopleCore {

    public static ArrayList<PeopleEntity> getAllPeople() {
        return new PeopleDAO().getAllPeople();
    }

    public static ArrayList<PeopleEntity> getPeopleFromFlat(int n){
        return new PeopleDAO().getPeopleFromFlat(n);
    }

    public static void createPeopleForFlat(Map<String,String[]> parametre,String id){
        new PeopleDAO().createPeopleForFlat(parametre,id);
    }

    public static void deletePeople(String id){
        new PeopleDAO().deletePeople(id);
    }

    public static void updatePeople(Map<String,String[]> parametre,String id){
        new PeopleDAO().updatePeople(parametre,id);
    }

}