package com.uca.dao;

import com.uca.entity.UserEntity;

import org.mindrot.jbcrypt.*;

import java.sql.*;
import java.util.ArrayList;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import java.util.Map;

public class UserDAO extends _Generic<UserEntity> {

    public ArrayList<UserEntity> getAllUsers() {
        ArrayList<UserEntity> entities = new ArrayList<>();
        try {
            PreparedStatement preparedStatement = this.connect.prepareStatement("SELECT * FROM users ORDER BY id ASC;");
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                UserEntity entity = new UserEntity();
                entity.setId(resultSet.getInt("username"));
                entity.setFirstName(resultSet.getString("firstname"));
                entity.setLastName(resultSet.getString("lastname"));

                entities.add(entity);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return entities;
    }

    public void createUser(Map<String,String[]> parametres){
        Connection connection = this.connect;
        
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("INSERT INTO users(firstname, lastname, email, username, password) VALUES(?, ?, ?, ?, ?);");
            statement.setString(1, parametres.get("firstname")[0]);
            statement.setString(2, parametres.get("lastname")[0]);
            statement.setString(3, parametres.get("email")[0]);
            statement.setString(4, parametres.get("username")[0]);
            statement.setString(5, BCrypt.hashpw(parametres.get("password")[0], BCrypt.gensalt())); //hacher et saler le mot de passe
            statement.executeUpdate();
        }catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public UserEntity create(UserEntity obj) {
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("INSERT INTO users(firstname, lastname, email, username, password) VALUES(?, ?);",Statement.RETURN_GENERATED_KEYS);
            statement.setString(1, obj.getFirstName());
            statement.setString(2, obj.getLastName());
            statement.setString(3, obj.getEmail());
            statement.setString(4, obj.getPassword());
            statement.executeUpdate();
            ResultSet resultSet = statement.getGeneratedKeys();
            if(resultSet.next()){
                int id = resultSet.getInt(1);
                obj.setId(id);
            }
            return obj;
        }
        catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not insert into database !");
        }
    }

    public boolean UserValide(String username, String password){
        Connection connection = this.connect;
        try {
            PreparedStatement statement = connection.prepareStatement("SELECT password FROM users where username=?;");
            statement.setString(1, username);
            ResultSet resultSet = statement.executeQuery();
            if (resultSet.next()) {
                return BCrypt.checkpw(password, resultSet.getString("password"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    @Override
    public void delete(UserEntity obj) {
        Connection connection = this.connect;
        try {
            PreparedStatement statement;
            statement = connection.prepareStatement("DELETE FROM users WHERE id = ?");
            statement.setInt(1, obj.getId());
            statement.executeUpdate();
        }
        catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not delete from database !");
        }
    }
}
