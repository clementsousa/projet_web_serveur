package com.uca.dao;

import java.sql.*;



public class _Initializer {

    public static void Init(){
        Connection connection = _Connector.getInstance();

        try {
            PreparedStatement statement;

            //Init articles table
            statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS users (username varchar(100) PRIMARY KEY, firstname varchar(100), lastname varchar(100), email varchar(100), password varchar(256)) ; ");
            statement.executeUpdate();
        } catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not create database for users !");
        }

        try {
            PreparedStatement statement;

            //Init articles table
            statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS buildings (idBuilding integer primary key auto_increment, name varchar(100), address varchar(100));");            
            statement.executeUpdate();
            

        } catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not create database for building !");
        }

        try {
            PreparedStatement statement;

            //Init articles table
            statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS unions (idBuilding integer , name varchar(100), nameRef varchar(100), phoneNum varchar(100), email varchar(100), FOREIGN key (idbuilding) REFERENCES buildings)");
            statement.executeUpdate();


        } catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not create database for unions !");
        }

        try {
            PreparedStatement statement;

            //Init articles table
            statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS flats (idFlat integer PRIMARY KEY auto_increment,idBuilding integer, floor int, num int, area FLOAT, FOREIGN key (idbuilding) REFERENCES buildings);");
            statement.executeUpdate();

        } catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not create database for flats !");
        }

        try {
            PreparedStatement statement;

            //Init articles table
            statement = connection.prepareStatement("CREATE TABLE IF NOT EXISTS people (idPeople INT AUTO_INCREMENT PRIMARY KEY,idFlat integer, lastName varchar(100), firstName varchar(100), phoneNum varchar(100), isRenter BOOLEAN, FOREIGN key (idFlat) REFERENCES flats);");
            statement.executeUpdate();


        } catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not create database for people !");
        }


    }

    public static void Clear(){
        Connection connection = _Connector.getInstance();
        // Clear des données
        try {
            PreparedStatement statement;
            String[] tables = {"unions", "people", "users", "flats", "buildings"};
            for (String table : tables) {
                String query = "DROP TABLE IF EXISTS " + table;
                statement = connection.prepareStatement(query);
                statement.executeUpdate();
            }
        } catch (Exception e){
            System.out.println(e.toString());
            throw new RuntimeException("could not remove element from database");
        }
        
    }
    public static void Test(){
        
        Connection connection = _Connector.getInstance();
        
        PreparedStatement statement;

        try {
            // Generate building
            statement = connection.prepareStatement("INSERT INTO buildings(name, address) VALUES(?, ?);");
            statement.setString(1, "Paquerettes");
            statement.setString(2, "19 rue du printemps");
            statement.executeUpdate();

            statement = connection.prepareStatement("INSERT INTO buildings(name, address) VALUES(?, ?);");
            statement.setString(1, "Rose");
            statement.setString(2, "19 rue de l'automne");
            statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("could not add in database for buildings !");
        }
        
        try {
            // generate union
            statement = connection.prepareStatement("INSERT INTO unions(idBuilding, name, nameRef, phoneNum, email) VALUES(?, ?, ?, ?, ?);");
            statement.setInt(1, 1);
            statement.setString(2, "PaKontant");
            statement.setString(3, "Jean-Jacques");
            statement.setString(4, "0473202020");
            statement.setString(5, "jean-jakdu63@gmail.com");
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("could not add in database for unions !");
        }
        
        try {
            // generate flat
            statement = connection.prepareStatement("INSERT INTO flats(idBuilding, floor, num, area) VALUES(?, ?, ?, ?);");
            statement.setInt(1, 1);
            statement.setString(2, "1");
            statement.setString(3, "0");
            statement.setString(4, "18");
            statement.executeUpdate();
        
            statement = connection.prepareStatement("INSERT INTO flats(idBuilding, floor, num, area) VALUES(?, ?, ?, ?);");
            statement.setInt(1, 1);
            statement.setString(2, "1");
            statement.setString(3, "1");
            statement.setString(4, "24");
            statement.executeUpdate();

            statement = connection.prepareStatement("INSERT INTO flats(idBuilding, floor, num, area) VALUES(?, ?, ?, ?);");
            statement.setInt(1, 2);
            statement.setString(2, "2");
            statement.setString(3, "1");
            statement.setString(4, "24");
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("could not add in database for flats !");
        }
        
        try {
            // generate people
            statement = connection.prepareStatement("INSERT INTO people(idFlat, lastName, firstName, phoneNum, isRenter) VALUES(?, ?, ?, ?, ?);");
            statement.setInt(1, 2);
            statement.setString(2, "Ton");
            statement.setString(3, "Barnabé");
            statement.setString(4, "0458645484");
            statement.setBoolean(5, true);
            statement.executeUpdate();
        
            statement = connection.prepareStatement("INSERT INTO people(idFlat, lastName, firstName, phoneNum, isRenter) VALUES(?, ?, ?, ?, ?);");
            statement.setInt(1, 1);
            statement.setString(2, "Dupont");
            statement.setString(3, "Lucas");
            statement.setString(4, "0808656565");
            statement.setBoolean(5, false);
            statement.executeUpdate();

            statement = connection.prepareStatement("INSERT INTO people(idFlat, lastName, firstName, phoneNum, isRenter) VALUES(?, ?, ?, ?, ?);");
            statement.setInt(1, 1);
            statement.setString(2, "Nook");
            statement.setString(3, "Tom");
            statement.setString(4, "0677884455");
            statement.setBoolean(5, true);
            statement.executeUpdate();

            statement = connection.prepareStatement("INSERT INTO people(idFlat, lastName, firstName, phoneNum, isRenter) VALUES(?, ?, ?, ?, ?);");
            statement.setInt(1, 3);
            statement.setString(2, "Fuyat");
            statement.setString(3, "Roger");
            statement.setString(4, "0473849585");
            statement.setBoolean(5, false);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("could not add in database for people !");
        }

    }
}
