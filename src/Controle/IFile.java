/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Controle;

import Entity.OTraduction;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author Bayrem
 */
public class IFile {
    private FileInputStream file ;
    private ObjectInputStream OIS ;
    
    public IFile(String path ) {
        
            try {
                this.file = new FileInputStream(path);
                
            } catch (FileNotFoundException ex) {
                javax.swing.JOptionPane.showMessageDialog(null,  "Eureur fichier Introuvable ");
            }
            try {
            this.OIS = new ObjectInputStream(file);
            
        } catch (IOException ex) {
           javax.swing.JOptionPane.showMessageDialog(null,   "Eureur de Input ");
        }
        
    }
  

   public Object write_EFile (){
        if (OIS == null) return null;
        try {
            
            return OIS.readObject();
       
        } catch (java.io.EOFException ende) {
            return null; // Dateiende erreicht: kein Fehler
        } catch (ClassNotFoundException ex) {
            javax.swing.JOptionPane.showMessageDialog(null,  "Objet Introuvable dans le fichier ");
        } catch (IOException ex) {
            javax.swing.JOptionPane.showMessageDialog(null,  "Eureur de Input ");
            
        }
        
        return null ;
        }
}
