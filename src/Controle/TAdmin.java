/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Controle;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.Statement;
import Entity.OAdmin ;
/**
 *
 * @author Bayrem
 */

public class TAdmin {
    private Connection C ;

    public TAdmin() {
         try {
            C =  DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "hr","hr");
	} 
         catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection à la base des données");
	}
    }
    
    public Boolean Find_Admin (OAdmin A) {
        try {
        if (C != null) {
          Statement stmt ;
          String query = "select * from ADMIN where LOGIN = '"+A.getLogin()+"' and PASSWORD = '"+A.getPassword()+"'" ;
          stmt = C.createStatement();
          ResultSet rs= stmt.executeQuery(query);
          if (rs.next()){
             return  true ;
          }
        }
         } catch (SQLException ex){
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection à la base des données");   
        }
        return false ;
        
    }
            

}
