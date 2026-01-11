package DAO;

import Model.Etudiant;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DBConnexion {
    private String url = "jdbc:mysql://localhost:8889/introjdbc";
    private String user = "root";
    private String pass = "root";

    public void addEtudiant(Etudiant et){
        try {
            Connection connection = DriverManager.getConnection(url,user,pass);
            PreparedStatement stmt = connection.prepareStatement("INSERT INTO étudiant(nom,niveau) VALUES(?,?)");
            stmt.setString(1,et.getNom());
            stmt.setString(2, et.getNiveau());
            stmt.executeUpdate();
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
    public List<Etudiant> getAllEtudiants(){
        List<Etudiant> etudiants = new ArrayList<>();
        try (Connection connection = DriverManager.getConnection(url,user,pass);
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery("SELECT * FROM étudiant")
        ){
                while (resultSet.next()){
                    Etudiant e = new Etudiant();
                    e.setId(resultSet.getInt("id"));
                    e.setNom(resultSet.getString("nom"));
                    e.setNiveau(resultSet.getString("niveau"));
                    etudiants.add(e);
                   // System.out.println("ID : "+ resultSet.getInt("id")+ " -- Nom : "+resultSet.getString("nom")+" -- Niveau : "+resultSet.getString("niveau"));
                }
        }catch (SQLException e){
            System.out.println("Erreur : "+e.getMessage());
        }
        return etudiants;
    }
    public void deleteEtudiant(int id){
        try (
                Connection connection = DriverManager.getConnection(url,user,pass);
                PreparedStatement stmt = connection.prepareStatement("DELETE FROM étudiant WHERE id=?");
        ){
                stmt.setInt(1,id);
                int ok = stmt.executeUpdate();
                if(ok==1){
                    System.out.println("Supprime avec succes");
                }else {
                    System.out.println("Etudiant non trouv");
                }
        }catch (SQLException e){
            System.out.println("Erreur : "+e.getMessage());
        }
    }
    public void updateEtudiant(Etudiant et){
        try (
                Connection connection = DriverManager.getConnection(url,user,pass);
                PreparedStatement stmt = connection.prepareStatement("UPDATE étudiant SET nom=?, niveau=? WHERE id=?")
        ){
            stmt.setString(1,et.getNom());
            stmt.setString(2,et.getNiveau());
            stmt.setInt(3,et.getId());
            stmt.executeUpdate();
        }catch (SQLException e){
            System.out.println("Erreur : "+e.getMessage());
        }
    }
    public Etudiant getEtudiantByID(int id){
        try (
                Connection connection = DriverManager.getConnection(url,user,pass);
                PreparedStatement statement = connection.prepareStatement("SELECT * FROM étudiant WHERE id=?")
        ){
            statement.setInt(1,id);
            ResultSet resultSet = statement.executeQuery();
            if(resultSet.next()){
                Etudiant et = new Etudiant(resultSet.getInt("id"),resultSet.getString("nom"),resultSet.getString("niveau"));
                resultSet.close();
                return et;
            }
        }catch (SQLException e){

        }
        return null;
    }

}
