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
import Entity.OTraduction ;
/**
 *
 * @author Bayrem
 */
public class TTraduction {
     private Connection C ;

     
    public TTraduction() {
         try {
            C =  DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:XE", "hr","hr");
	} 
         catch (SQLException e) {
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection xxxxx à la base des données");
	}
    }
    
    
    public Boolean Find_Traduction_FR (OTraduction T) {
      
        try {
        if (C != null) {
          Statement stmt ;
          String query = "select AN , TYPEF , EXEMPLEF , TYPEA , EXEMPLEA from TRADUCTION where FR= '"+T.getFR()+"'"  ;
          stmt = C.createStatement();
          ResultSet rs= stmt.executeQuery(query);
          if (rs.next()){
              T.setAN(rs.getString("AN"));
              T.setAN_Exemp(rs.getString("EXEMPLEA"));
              T.setAN_Type(rs.getString("TYPEA"));
              T.setFR_Exemp(rs.getString("EXEMPLEF"));
              T.setFR_Type(rs.getString("TYPEF"));
              
            return true ;
          }
        }
         } catch (SQLException ex){
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection à la base des données");  
            
        }
        return false ;
        
    }
    
    
       public Boolean Find_Traduction_AN (OTraduction T) {
      
           try {
        if (C != null) {
          Statement stmt ;
          String query = "select FR , TYPEF , EXEMPLEF , TYPEA , EXEMPLEA from TRADUCTION where AN= '"+T.getAN()+"'"  ;
          stmt = C.createStatement();
          ResultSet rs= stmt.executeQuery(query);
          if (rs.next()){
              T.setFR(rs.getString("FR"));
              T.setAN_Exemp(rs.getString("EXEMPLEA"));
              T.setAN_Type(rs.getString("TYPEA"));
              T.setFR_Exemp(rs.getString("EXEMPLEF"));
              T.setFR_Type(rs.getString("TYPEF"));
             return true ;
          }
        }
         } catch (SQLException ex){
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection à la base des données");   
        }
        return false ;
        
    }
       
       
 public Boolean ADD_Traduction(OTraduction T) {
      
     try {
        if (C != null) {
          Statement stmt ;
          String query = "insert into TRADUCTION Values ('"+T.getFR()+"','"+T.getFR_Type()+"','"+T.getFR_Exemp()+"','"+T.getAN()+"','"+T.getAN_Type()+"','"+T.getAN_Exemp()+"')" ;
          stmt = C.createStatement();
          ResultSet rs= stmt.executeQuery(query);
          if (rs.next()){
               return   true ;
          }
        }
         } catch (SQLException ex){
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection à la base des données");   
   
         }
       
        return false ;
    }   
       
       
  public Boolean Modify_Traduction_FR(OTraduction T) {
        
      try {
        if (C != null) {
          Statement stmt ;
          String query = query = "update TRADUCTION set AN = '"+T.getAN() + "' , TYPEF = '"+T.getFR_Type() + "' , EXEMPLEF ='"+T.getFR_Exemp()+"' , TYPEA ='"+T.getAN_Type()+"', EXEMPLEA ='"+T.getAN_Exemp()+"'  where FR= '"+T.getFR()+"'"  ;
                         
          stmt = C.createStatement();
          ResultSet rs= stmt.executeQuery(query);
           if (rs.next()){
               return   true ;
          }
        }
         } catch (SQLException ex){
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection à la base des données");   
    
         }
        return false  ;
        
    }
           
  
 public Boolean Modify_Traduction_AN(OTraduction T) {
       
     try {
        if (C != null) {
          Statement stmt ;
          String query = query = "update TRADUCTION set FR = '"+T.getFR() + "' , TYPEF = '"+T.getFR_Type() + "' , EXEMPLEF ='"+T.getFR_Exemp()+"' , TYPEA ='"+T.getAN_Type()+"', EXEMPLEA ='"+T.getAN_Exemp()+"'  where AN= '"+T.getAN()+"'"  ;
                         
          stmt = C.createStatement();
          ResultSet rs= stmt.executeQuery(query);
          if (rs.next()){
               return   true ;
          }
        }
         } catch (SQLException ex){
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection à la base des données");
          
        }
        return false  ;
        
    }
       
 
 public Boolean DELETE_Traduction_FR(OTraduction T) {
       
     try {
        if (C != null) {
          Statement stmt ;
          String query = query = "delete  from TRADUCTION  where FR= '"+T.getFR()+"'"  ;
                         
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
 
  public Boolean DELETE_Traduction_AN(OTraduction T) {
     
      try {
        if (C != null) {
          Statement stmt ;
          String query = query = "delete  from TRADUCTION  where AN= '"+T.getAN()+"'"  ;
                         
          stmt = C.createStatement();
          ResultSet rs= stmt.executeQuery(query);
          if (rs.next()){
               return   true ;
          }
        }
         } catch (SQLException ex){
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection à la base des données");   
           
        }
        return false ;
        
    } 
  
  public Boolean Export_Traduction (String ch) {
      EFile f = new EFile (ch) ;
        try {
        if (C != null) {
          Statement stmt ;
          String query = "select FR, AN , TYPEF , EXEMPLEF , TYPEA , EXEMPLEA from TRADUCTION "  ;
          stmt = C.createStatement();
          ResultSet rs= stmt.executeQuery(query);
          while (rs.next()){
             OTraduction OT = new OTraduction(rs.getString("FR"),rs.getString("TYPEF"),rs.getString("EXEMPLEF"),rs.getString("AN"),rs.getString("TYPEA"),rs.getString("EXEMPLEA"));
             f.write_EFile(OT);
          }
          return true ;
        }
         } catch (SQLException ex){
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection à la base des données");  
            
        }
        return false ;
        
    }
   public Boolean Import_Traduction (String ch) {
      IFile f = new IFile (ch) ;
        try {
        if (C != null) {
            while (f.write_EFile()!= null)
            { OTraduction OT = (OTraduction) f.write_EFile() ;
          Statement stmt ;
          String query = "insert into TRADUCTION Values ('"+OT.getFR()+"','"+OT.getFR_Type()+"','"+OT.getFR_Exemp()+"','"+OT.getAN()+"','"+OT.getAN_Type()+"','"+OT.getAN_Exemp()+"')" ;
          stmt = C.createStatement();
          ResultSet rs= stmt.executeQuery(query);
          }
          return true ;
        }
         } catch (SQLException ex){
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Connection à la base des données");  
            
        }
        return false ;
        
    }
  
}
