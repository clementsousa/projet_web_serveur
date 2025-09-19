package com.uca.dao;

import com.uca.entity.PeopleEntity;

import java.sql.*;
import java.util.ArrayList;
import java.util.Map;


public class PeopleDAO extends _Generic<PeopleEntity> {

    public ArrayList<PeopleEntity> getAllPeople() {
        ArrayList<PeopleEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT idPeople, idFlat, lastName, firstName, phoneNum, isRenter FROM People ORDER BY idFlat ASC;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                PeopleEntity entity = new PeopleEntity();                
                entity.setIdFlat(resultSet.getInt("idFlat"));
                entity.setLastName(resultSet.getString("lastName"));
                entity.setFirstName(resultSet.getString("firstName"));
                entity.setPhoneNum(resultSet.getString("phoneNum"));
                entity.setIsRenter(resultSet.getBoolean("isRenter"));
                entity.setIdPeople(resultSet.getInt("idPeople"));
                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }

    public ArrayList<PeopleEntity> getPeopleFromFlat(int n) {
        ArrayList<PeopleEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT idPeople,idFlat, lastName, firstName, phoneNum, isRenter FROM People where idFlat=?;");
            preparedStatement.setInt(1,n);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                PeopleEntity entity = new PeopleEntity();
                entity.setIdPeople(resultSet.getInt("idPeople"));
                entity.setIdFlat(resultSet.getInt("idFlat"));
                entity.setLastName(resultSet.getString("lastName"));
                entity.setFirstName(resultSet.getString("firstName"));
                entity.setPhoneNum(resultSet.getString("phoneNum"));
                entity.setIsRenter(resultSet.getBoolean("isRenter"));
                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return entities;

        
    }

    public void createPeopleForFlat(Map<String,String[]> parametres,String id){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("INSERT INTO people(idFlat, lastName, firstName, phoneNum, isRenter) VALUES(?, ?, ?, ?, ?);");
            statement.setInt(1, Integer.parseInt(id));
            statement.setString(2, parametres.get("lastName")[0]);
            statement.setString(3, parametres.get("firstName")[0]);
            statement.setString(4, parametres.get("phoneNum")[0]);
            statement.setBoolean(5, Boolean.parseBoolean(parametres.get("isRenter")[0]));
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePeople(String id){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("DELETE from people where idPeople=?;");
            statement.setInt(1, Integer.parseInt(id));
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
        System.out.println("debug");
    }

    
    @Override
    public PeopleEntity create(PeopleEntity obj) {
        return obj;
    }
    @Override
    public void delete(PeopleEntity obj) {
       ;
    }

    public void updatePeople(Map<String,String[]> parametres,String id){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("UPDATE people SET lastName=?, firstName=?, phoneNum=?, isRenter=? where idPeople=?;");
            statement.setString(1, parametres.get("lastName")[0]);
            statement.setString(2, parametres.get("firstName")[0]);
            statement.setString(3, parametres.get("phoneNum")[0]);
            statement.setBoolean(4, Boolean.parseBoolean(parametres.get("isRenter")[0]));
            statement.setInt(5, Integer.parseInt(id));
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();

        }
    }
}
