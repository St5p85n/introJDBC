import DAO.DBConnexion;
import Model.Etudiant;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //    String url = "jdbc:mysql://localhost:3306/introjdbc";
    DBConnexion db = new DBConnexion();
    Etudiant et = db.getEtudiantByID(6);
    if(et!=null){
        System.out.println("Etudiant recherche est : ");
        System.out.println("ID: "+et.getId()+" -- Nom : "+et.getNom()+ " -- Niveau : "+et.getNiveau());
        db.updateEtudiant(et);

    }else {
        System.out.println("Etudiant n'existe pas");
    }
    //Etudiant et = new Etudiant();
    //et.setNom("Sadio");
    //et.setNiveau("M1GL");
    //et.setId(3);
    //System.out.println("Liste avant update");
    //db.getAllEtudiants().forEach(e->System.out.println("ID: "+e.getId()+" -- Nom : "+e.getNom()+ " -- Niveau : "+e.getNiveau()));

    //db.updateEtudiant(et);
    //db.addEtudiant(et);
    // db.deleteEtudiant(1);
    System.out.println("Liste apres update");
    db.getAllEtudiants().forEach(e->System.out.println("ID: "+e.getId()+" -- Nom : "+e.getNom()+ " -- Niveau : "+e.getNiveau()));
}
