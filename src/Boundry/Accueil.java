/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Boundry;

import Controle.TAdmin;
import Entity.OAdmin;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;

/**
 *
 * @author Bayrem
 */
public class Accueil extends JFrame {
    
    
    private JLabel LNotif = new JLabel("");
    private JLabel LLogin = new JLabel("Username :");
    private JLabel LPassword = new JLabel("Password :");
    private JRadioButton Reg_User = new JRadioButton("En tant que utilisateur ");
    private JRadioButton Admin_User = new JRadioButton("En tant que administrateur");
    private JTextField TLogin = new JTextField("");
    private JTextField TPassword = new JTextField("");
    private JButton BNext = new JButton("Suivant");
    private JButton BReset = new JButton("Annuler");
    private ButtonGroup G = new ButtonGroup();
  
                

    public Accueil() {
        
        this.setTitle("Accueil");
        this.setSize(300, 300);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);
        this.setLocale(java.util.Locale.getDefault());
        this.getContentPane().setBackground(null);
        
       
	
	Reg_User.setBounds(20, 10, 200, 20);
        Admin_User.setBounds(20, 40, 200, 20);
        LLogin.setBounds(20, 70, 100,20);
        TLogin.setBounds(90, 70, 100,20);
        TLogin.setForeground(Color.BLUE);
	LPassword.setBounds(20, 100, 100, 20);
        TPassword.setBounds(90, 100, 100, 20);
        TPassword.setForeground(Color.BLUE);
        BNext.setBounds(20, 130, 100, 25);
        BNext.setForeground(Color.WHITE);
        BNext.setBackground(Color.BLUE);
        BReset.setBounds(120, 130, 100, 25);
        BReset.setBackground(Color.BLUE);
        BReset.setForeground(Color.WHITE);
        LNotif.setBounds(20, 160, 200, 20);
        LNotif.setForeground(Color.red);
                    G.add(Reg_User);
                    G.add(Admin_User);
                    
        ActionListener EAdmin_User,EReg_User,ENext,EReset;
       
        EAdmin_User = new ActionListener () {
   @Override
           public void actionPerformed (ActionEvent e)
          {
           BNext.setEnabled(false);
           BReset.setEnabled(false);
           TLogin.setEnabled(true);
	   TPassword.setEnabled(true);
          }        
      };
               
        EReg_User = new ActionListener () {
  @Override
          public void actionPerformed (ActionEvent e)
          {LNotif.setText("");
           BNext.setEnabled(true);
           BReset.setEnabled(false);
           TLogin.setText("");
           TPassword.setText("");
           TLogin.setEnabled(false);
           TPassword.setEnabled(false);
          }    
       };
                    
     TLogin.addKeyListener(new KeyAdapter() {
  @Override
       public void keyTyped(KeyEvent e) {
        if( e.getSource()==TLogin ){    
            BNext.setEnabled(true);
            BReset.setEnabled(true);}
       }});
      
    
    TPassword.addKeyListener(new KeyAdapter() {
 @Override
      public void keyTyped(KeyEvent e) {
        if( e.getSource()==TPassword){
            BNext.setEnabled(true);
            BReset.setEnabled(true);}
      }});         
       
    
   ENext = new ActionListener () {
 @Override
      public void actionPerformed (ActionEvent e){
         if (Reg_User.isSelected()) { 
             User U = new User () ;
              TLogin.setText("");
              TPassword.setText("");}
         else {
               TAdmin TA = new TAdmin () ;
               OAdmin OA = new OAdmin(TLogin.getText(),TPassword.getText());                 
               if (TA.Find_Admin(OA)==true ){
                  Admin A = new Admin (OA.getLogin()) ;
                  TLogin.setText("");
                  TPassword.setText("");}
               else {
                   LNotif.setText("Login ou Password introuvable");
                    }
              }
         } 
   };

    EReset = new ActionListener () {
 @Override
     public void actionPerformed (ActionEvent e){
         TLogin.setText("");
         TPassword.setText("");
      }    
   };
        
       Admin_User.addActionListener(EAdmin_User);
       Reg_User.addActionListener(EReg_User);
       BNext.addActionListener(ENext);
       BReset.addActionListener(EReset);
 
        this.getContentPane().add(LNotif);
        this.getContentPane().add(LLogin);
        this.getContentPane().add(LPassword);
        this.getContentPane().add(TLogin).setEnabled(false);
        this.getContentPane().add(TPassword).setEnabled(false);
	this.getContentPane().add(Reg_User);
        this.getContentPane().add(Admin_User);
        this.getContentPane().add(BNext).setEnabled(false);
        this.getContentPane().add(BReset).setEnabled(false);

        this.setVisible(true);
    }
       
    
}
