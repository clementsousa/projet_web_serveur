package com.uca.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

import com.uca.entity.BuildingEntity;


public class BuildingDAO extends _Generic<BuildingEntity> {

    public ArrayList<BuildingEntity> getAllBuildings() {
        ArrayList<BuildingEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM buildings ORDER BY idBuilding ASC;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                BuildingEntity entity = new BuildingEntity();
                entity.setIdBuilding(resultSet.getInt("idbuilding"));
                entity.setName(resultSet.getString("name"));
                entity.setAddress(resultSet.getString("address"));
                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }
    @Override
    public BuildingEntity create(BuildingEntity obj) {
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("INSERT INTO buildings(firstname, lastname) VALUES(?, ?);");
            statement.setString(1, obj.getName());
            statement.setString(2, obj.getAddress());
            statement.executeUpdate();
            return obj;
        }
        catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not insert into database !");
        }
    }

    public BuildingEntity getInfoBuilding(int n){
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT idbuilding,name,address FROM Buildings where idbuilding=?;");
            preparedStatement.setInt(1,n);
            
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                BuildingEntity entity = new BuildingEntity();
                entity.setIdBuilding(resultSet.getInt("idbuilding"));
                entity.setName(resultSet.getString("name"));
                entity.setAddress(resultSet.getString("address"));
                return entity;
            }
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("could not find building in database !");
        }
    }

    public Map<String, Float[]> getStatsPerBuilding(){
        Map<String, Float[]> entities = new HashMap<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT idBuilding as id, COUNT(DISTINCT flats.idFlat) AS AllFlats FROM flats group by idBuilding;");
            
            ResultSet resultSet = preparedStatement.executeQuery();
            while(resultSet.next()){
                Float[] tab= new Float[2];
                String id=resultSet.getString("id");
                tab[0]=0.0f;
                tab[1]=resultSet.getFloat("AllFlats");
                
                entities.put(id,tab) ; 
            }

            preparedStatement = this.connect.prepareStatement("SELECT idBuilding as id, COUNT(DISTINCT flats.idFlat) AS rentedFlats FROM people natural join flats WHERE isRenter = true group by idBuilding;");
            
            resultSet = preparedStatement.executeQuery();
            
            while(resultSet.next()){
                
                String id=resultSet.getString("id");
                Float[] tab=entities.get(id);
                tab[0]=resultSet.getFloat("rentedFlats");
                entities.put(id,tab) ;
            }
            

        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("could not find building in database !");
        }
        
        return entities;
    }

    public void createBuilding(Map<String,String[]> params){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("INSERT INTO buildings(name, address) VALUES(?, ?);");
            statement.setString(1, params.get("name")[0]);
            statement.setString(2, params.get("address")[0]);
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        } 
    }

    public void deleteBuilding(String id){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("DELETE from people where idFlat in (SELECT idFlat from flats where idBuilding=?);DELETE from flats where idBuilding=?; DELETE from unions where idBuilding=?;DELETE from buildings where idBuilding=?;");
            statement.setInt(1, Integer.parseInt(id));
            statement.setInt(2, Integer.parseInt(id));
            statement.setInt(3, Integer.parseInt(id));
            statement.setInt(4, Integer.parseInt(id));
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        } 
    }



    @Override
    public void delete(BuildingEntity obj) {
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("DELETE FROM buildings WHERE id = ?");
            statement.setInt(1, obj.getIdBuilding());
            statement.executeUpdate();
        }
        catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not delete from database !");
        }
    }

    public void updateBuilding(Map<String,String[]> parametres,String id){
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("UPDATE buildings SET name=?, address=? where idBuilding = ?;");
            statement.setString(1, parametres.get("name")[0]);
            statement.setString(2, parametres.get("address")[0]);
            statement.setInt(3, Integer.parseInt(id));
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();

        }
    }
}
