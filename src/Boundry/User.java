/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Boundry;

import Controle.TTraduction;
import Entity.OTraduction;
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
public class User extends JFrame {
    private int choix = 0 ;
    private JLabel LNotif = new JLabel("");
    private JLabel LWell = new JLabel("Bienvenue");
    private JLabel LwellT = new JLabel("");
    private JLabel LFrToAn = new JLabel("Français ====> Anglais");
    private JLabel LMot = new JLabel("Mot : ");
    private JLabel LType_FR = new JLabel("Type : ");
    private JLabel LType_AN = new JLabel("Type : ");
    private JLabel LTran = new JLabel("Traduction : ");
    private JLabel LExemp_FR = new JLabel("Exemple et Définition : ");
    private JLabel LExemp_AN = new JLabel("Exemple et Définition : ");

    private JLabel LTypeT_FR = new JLabel("");
    private JLabel LTypeT_AN = new JLabel("");
    private JLabel LTranT = new JLabel("");
    private JLabel LExempT_FR = new JLabel("");
    private JLabel LExempT_AN = new JLabel("");

    private JTextField TMot = new JTextField("");
    
    private JButton BSwitch = new JButton("Changer");
    private JButton BFind = new JButton("Traduire");
    private JButton BAnnul = new JButton("Annuler");
    
    public User() {
        
        this.setTitle("Dictionnaire");
        this.setSize(600, 500);
        this.setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);
        this.setLocale(java.util.Locale.getDefault());
        this.getContentPane().setBackground(null);
        
        LNotif.setBounds(50, 400, 300, 25);
        this.getContentPane().add(LNotif);
        LWell.setBounds(245, 10, 200, 25);
        this.getContentPane().add(LWell);
        LFrToAn.setBounds(215, 100, 200, 25);
        this.getContentPane().add(LFrToAn);
        LMot.setBounds(50, 150, 150, 25);
        this.getContentPane().add(LMot);
        LType_FR.setBounds(50, 180, 100, 25);
        this.getContentPane().add(LType_FR);
        LType_AN.setBounds(350, 180, 100, 25);
        this.getContentPane().add(LType_AN);
        LTran.setBounds(350, 150, 100, 25);
        this.getContentPane().add(LTran);
        LExemp_FR.setBounds(50, 210, 150, 25);
        this.getContentPane().add(LExemp_FR);
        LExemp_AN.setBounds(350, 210, 150, 25);
        this.getContentPane().add(LExemp_AN);

        
        LTypeT_FR.setBounds(120, 180, 100, 25);
        LTypeT_FR.setForeground(Color.BLUE);
        this.getContentPane().add(LTypeT_FR);
        LTypeT_AN.setBounds(420, 180, 100, 25);
        LTypeT_AN.setForeground(Color.BLUE);
        this.getContentPane().add(LTypeT_AN);
        LTranT.setBounds(420, 150, 100, 25);
        LTranT.setForeground(Color.BLUE);
        this.getContentPane().add(LTranT);
        LExempT_FR.setBounds(50, 240, 100, 25);
        LExempT_FR.setForeground(Color.BLUE);
        this.getContentPane().add(LExempT_FR);
        LExempT_AN.setBounds(350, 240, 100, 25);
        LExempT_AN.setForeground(Color.BLUE);
        this.getContentPane().add(LExempT_AN);
        
        TMot.setBounds(120, 150, 100, 25);
        TMot.setForeground(Color.BLUE);
        this.getContentPane().add(TMot);
        
        BSwitch.setBounds(230, 60, 100, 25);
        BSwitch.setBackground(Color.GRAY);
        BSwitch.setForeground(Color.BLACK);
        this.getContentPane().add(BSwitch);
        BFind.setBounds(230, 150, 100, 25);
        BFind.setBackground(Color.BLUE);
        BFind.setForeground(Color.WHITE);
        this.getContentPane().add(BFind);
        BAnnul.setBounds(230, 350, 100, 25);
        BAnnul.setBackground(Color.BLUE);
        BAnnul.setForeground(Color.WHITE);
        this.getContentPane().add(BAnnul);
        
          ActionListener ESwitch;
      ESwitch = new ActionListener () {
 @Override 
         public void actionPerformed (ActionEvent e){
           if (choix == 0 ) {
              BSwitch.setText("Switch");
              LWell.setText("Wellcome");
              LFrToAn.setText("English ====> French ");
	      LMot.setText("Word:");
	      BFind.setText("Translate");
              BAnnul.setText("Reset");
              LTran.setText("Translation : ");
              LExemp_FR.setText("Definition and example");
              LExemp_AN.setText("Definition and example");
             
              choix = 1 ;
            }
            else{  
               BSwitch.setText("Changer");
              LWell.setText("Bienvenue");
              LFrToAn.setText("Français ====> Anglais ");
	      LMot.setText("Mot:");
	      BFind.setText("Traduire");
              BAnnul.setText("Annuler");
              LTran.setText("Traduction : ");
              LExemp_FR.setText("Exemple et définition");
              LExemp_AN.setText("Exemple et définition");
              
              choix = 0 ;
            
            
            }
             TMot.setText("");
             LTranT.setText("");
             LTypeT_FR.setText("");
	     LExempT_FR.setText("");
             LTypeT_AN.setText("");
             LExempT_AN.setText("");
             LNotif.setText(""); 

        }};
       BSwitch.addActionListener (ESwitch);
        
       ActionListener EBFind;
      EBFind = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {   TTraduction T = new TTraduction();
              Boolean Notif ;
              if (choix == 0){
                 OTraduction OT_FR = new OTraduction (TMot.getText(),"","","","","")   ;
                 Notif = T.Find_Traduction_FR(OT_FR);
                 LTypeT_FR.setText(OT_FR.getFR_Type());
                 LTypeT_AN.setText(OT_FR.getAN_Type());
                 LTranT.setText(OT_FR.getAN());
                 LExempT_FR.setText(OT_FR.getFR_Exemp());
                 LExempT_AN.setText(OT_FR.getAN_Exemp());
                
                 if (Notif==true ){LNotif.setText("Mot Trouvée"); LNotif.setForeground(Color.GREEN);}
                 else {LNotif.setText("Mot Non Trouvée"); LNotif.setForeground(Color.RED);}
               }
              else {
                 OTraduction OT_AN = new OTraduction ("","","",TMot.getText(),"","")   ;
                 Notif = T.Find_Traduction_AN(OT_AN);
                 LTypeT_FR.setText(OT_AN.getFR_Type());
                 LTypeT_AN.setText(OT_AN.getAN_Type());
                 LTranT.setText(OT_AN.getFR());
                 LExempT_FR.setText(OT_AN.getFR_Exemp());
                 LExempT_AN.setText(OT_AN.getAN_Exemp());
                
                 if (Notif==true ){LNotif.setText("Word Found"); LNotif.setForeground(Color.GREEN);}
                 else {LNotif.setText("Word Not Found"); LNotif.setForeground(Color.RED);}
              }
              
            
          }   
      };
        BFind.addActionListener (EBFind);  
        
         
        ActionListener EBAnnul;
      EBAnnul = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {  TMot.setText("");
             LTypeT_FR.setText("");
             LTypeT_AN.setText("");
             LTranT.setText("");
             LExempT_FR.setText("");
             LExempT_AN.setText(""); 
             LNotif.setText("");
          }   
      };
        BAnnul.addActionListener (EBAnnul); 
       
        
        
        this.setVisible(true);
    }
    
}
