package com.uca.dao;

import com.uca.entity.UnionEntity;

import java.sql.*;
import java.util.ArrayList;
import java.util.Map;


public class UnionDAO extends _Generic<UnionEntity> {

    public ArrayList<UnionEntity> getAllUnions() {
        ArrayList<UnionEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM Unions ORDER BY id ASC;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                UnionEntity entity = new UnionEntity();                
                entity.setIdBuilding(resultSet.getInt("idBuilding"));
                entity.setName(resultSet.getString("name"));
                entity.setNameRef(resultSet.getString("nameRef"));
                entity.setPhoneNum(resultSet.getString("phoneNum"));
                entity.setEmail(resultSet.getString("email"));
                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }

    public UnionEntity getUnionFromBuilding(int n) {
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT name,nameRef,phoneNum,email FROM Unions where idBuilding=?;");
            preparedStatement.setInt(1,n);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                UnionEntity entity = new UnionEntity();                
                
                entity.setName(resultSet.getString("name"));
                entity.setNameRef(resultSet.getString("nameRef"));
                entity.setPhoneNum(resultSet.getString("phoneNum"));
                entity.setEmail(resultSet.getString("email"));
                return entity;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;

        
    }
    
    public void createUnionForBuilding(Map<String,String[]> parametres,String id){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("INSERT INTO unions(idBuilding, name, nameRef, phoneNum, email) VALUES(?, ?, ?, ?, ?);");
            statement.setInt(1, Integer.parseInt(id));
            statement.setString(2, parametres.get("name")[0]);
            statement.setString(3, parametres.get("nameRef")[0]);
            statement.setString(4, parametres.get("phoneNum")[0]);
            statement.setString(5, parametres.get("email")[0]);
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateUnion(Map<String,String[]> parametres,String id){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("UPDATE unions SET name=?, nameRef=?, phoneNum=?, email=? where idBuilding=?;");
            
            statement.setString(1, parametres.get("name")[0]);
            statement.setString(2, parametres.get("nameRef")[0]);
            statement.setString(3, parametres.get("phoneNum")[0]);
            statement.setString(4, parametres.get("email")[0]);
            statement.setInt(5, Integer.parseInt(id));
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public UnionEntity create(UnionEntity obj) {
        return obj;
    }
    @Override
    public void delete(UnionEntity obj) {
       ;
    }
}
