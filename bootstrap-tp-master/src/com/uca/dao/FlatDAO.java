package com.uca.dao;

import com.uca.entity.FlatEntity;

import java.sql.*;
import java.util.ArrayList;
import java.util.Map;

public class FlatDAO extends _Generic<FlatEntity> {

    public ArrayList<FlatEntity> getAllFlats() {
        ArrayList<FlatEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT idFlat,idBuilding,floor,num,area FROM Flats ORDER BY idFlat ASC;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                FlatEntity entity = new FlatEntity();
                entity.setIdFlat(resultSet.getInt("idFlat"));                
                entity.setIdBuilding(resultSet.getInt("idBuilding"));
                entity.setFloor(resultSet.getInt("floor"));
                entity.setNum(resultSet.getInt("num"));
                entity.setArea(resultSet.getFloat("area"));
                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }

    public ArrayList<FlatEntity> getFlatsFromBuilding(int n) {
        ArrayList<FlatEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT idFlat,idBuilding,floor,num,area FROM Flats where idBuilding=?;");
            preparedStatement.setInt(1,n);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                FlatEntity entity = new FlatEntity();                
                entity.setIdFlat(resultSet.getInt("idFlat"));                
                entity.setIdBuilding(resultSet.getInt("idBuilding"));
                entity.setFloor(resultSet.getInt("floor"));
                entity.setNum(resultSet.getInt("num"));
                entity.setArea(resultSet.getFloat("area"));
                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return entities;

        
    }
    
    public FlatEntity getInfoFlat(int n){
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT idFlat,idbuilding,floor,num,area FROM Flats where idFlat=?;");
            preparedStatement.setInt(1,n);
            
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                FlatEntity entity = new FlatEntity();
                entity.setIdFlat(resultSet.getInt("idFlat"));                
                entity.setIdBuilding(resultSet.getInt("idBuilding"));
                entity.setFloor(resultSet.getInt("floor"));
                entity.setNum(resultSet.getInt("num"));
                entity.setArea(resultSet.getFloat("area"));
                return entity;
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("could not find building in database !");
        }
    }

    public void createFlatForBuilding(Map<String,String[]> parametres,String id){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("INSERT INTO flats(idBuilding, floor, num, area) VALUES(?, ?, ?, ?);");
            statement.setInt(1, Integer.parseInt(id));
            statement.setString(2, parametres.get("floor")[0]);
            statement.setString(3, parametres.get("num")[0]);
            statement.setString(4, parametres.get("area")[0]);
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteFlat(String id){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("DELETE from people where idFlat=?; DELETE from flats where idFlat=?");

            statement.setInt(1, Integer.parseInt(id));
            statement.setInt(2, Integer.parseInt(id));
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public FlatEntity create(FlatEntity obj) {
        return obj;
    }
    @Override
    public void delete(FlatEntity obj) {
       ;
    }

    public void updateFlat(Map<String,String[]> parametres,String id){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("UPDATE flats SET floor=?, num=?, area=? where idFlat=?;");
            statement.setString(1, parametres.get("floor")[0]);
            statement.setString(2, parametres.get("num")[0]);
            statement.setString(3, parametres.get("area")[0]);
            statement.setInt(4, Integer.parseInt(id));
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();

        }
    }
}
