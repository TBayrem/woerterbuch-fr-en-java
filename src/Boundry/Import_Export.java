/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Boundry;

import Controle.TTraduction;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

/**
 *
 * @author Bayrem
 */
public class Import_Export extends JFrame {
    private JLabel LPath = new JLabel("Path :");
    private JLabel LNotif = new JLabel("");
    private JTextField Path = new JTextField("");
    private JButton BOK = new JButton("");
    private JButton BAnnul = new JButton("Annuler");

    public Import_Export(final String ch ) {
        this.setTitle(ch);
        this.setSize(450, 180);
        this.setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);
        this.setLocale(java.util.Locale.getDefault());
        this.getContentPane().setBackground(null);
        LPath.setBounds(10, 10, 50, 25);
        LNotif.setBounds(10, 100, 200, 25);
        Path.setBounds(60, 10, 360, 25);
        BOK.setBounds(90, 55, 100, 25);
        BOK.setText(ch);
        BOK.setForeground(Color.WHITE);
        BOK.setBackground(Color.BLUE);
        BAnnul.setBounds(210, 55, 100, 25);
        BAnnul.setForeground(Color.WHITE);
        BAnnul.setBackground(Color.BLUE);
        this.getContentPane().add(LPath);
        this.getContentPane().add(LNotif);
        this.getContentPane().add(Path);
        this.getContentPane().add(BOK);
        this.getContentPane().add(BAnnul);
        
        ActionListener EOK;
      EOK = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {  TTraduction T = new TTraduction() ;
             Boolean Notif ;
              if ( ch.equalsIgnoreCase("Export"))
              {Notif = T.Export_Traduction(Path.getText());
              if (Notif== true ){LNotif.setText("Fichier Exportée");
                                 LNotif.setForeground(Color.GREEN);}
              else{LNotif.setText("Fichier Non Exportée");
                                 LNotif.setForeground(Color.RED);}}
              else {Notif =T.Import_Traduction(Path.getText());
              if (Notif== true ){LNotif.setText("Fichier Importée");
                                 LNotif.setForeground(Color.GREEN);}
              else{LNotif.setText("Fichier Non Importée");
                                 LNotif.setForeground(Color.RED);}}
              Path.setText("");
              
          }   
      };
        BOK.addActionListener (EOK);
          ActionListener EAnnul;
      EAnnul = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {  
              Path.setText("");
          }   
      };
        BAnnul.addActionListener (EAnnul);
        
        this.setVisible(true);
    }
    
}
