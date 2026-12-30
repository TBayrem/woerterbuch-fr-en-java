/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Controle;

import Entity.OTraduction;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Bayrem
 */
public class EFile  {
    
    private FileOutputStream file ;
    private ObjectOutputStream OOS ;
    
    public EFile(String path ) {
        try {
            try {
                this.file = new FileOutputStream(path);
                
            } catch (FileNotFoundException ex) {
                javax.swing.JOptionPane.showMessageDialog(null,  "Eureur du Création de fichier ");
            }
            
            this.OOS = new ObjectOutputStream(file);
            
        } catch (IOException ex) {
           javax.swing.JOptionPane.showMessageDialog(null,  "Eureur de Remplissage le fichier ");
        }
        
    }
  

   public void write_EFile (OTraduction OT){
        try {        
            OOS.writeUnshared(OT);
        } catch (IOException ex) {
            Logger.getLogger(EFile.class.getName()).log(Level.SEVERE, null, ex);
        }
       
        }
 
    
    

    /** Schreibt den Puffer und schließt die Datei; ohne diesen Aufruf konnte der Export leer bleiben. */
    public void close() {
        try {
            if (OOS != null) OOS.close();
        } catch (IOException ex) {
            Logger.getLogger(EFile.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}
