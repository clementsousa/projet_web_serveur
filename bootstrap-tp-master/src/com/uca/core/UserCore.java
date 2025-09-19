package com.uca.core;

import com.uca.dao.UserDAO;
import com.uca.entity.UserEntity;

import java.util.ArrayList;
import java.util.Map;

public class UserCore {

    public static ArrayList<UserEntity> getAllUsers() {
        return new UserDAO().getAllUsers();
    }

    public static void createUser(Map<String,String[]> parametres){
        new UserDAO().createUser(parametres);
    }

    public static boolean UserValide(String username, String password){
        return new UserDAO().UserValide(username, password);
    }

}
