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
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author Bayrem
 */
public class Admin extends JFrame {

    private int choix = 0;
    private JMenuBar menuBar = new JMenuBar();

    private JMenu menu1 = new JMenu("Administration");
    private JMenu menu2 = new JMenu("Import/Export");
    private JMenu menu3 = new JMenu("Imprimer");

    private JMenuItem ITran = new JMenuItem("Traduction");
    private JMenuItem IAdd = new JMenuItem("Ajouter");
    private JMenuItem IModify = new JMenuItem("Modifier");
    private JMenuItem IDelete = new JMenuItem("Supprimer");
    private JMenuItem IImport = new JMenuItem("Import");
    private JMenuItem IExport = new JMenuItem("Export");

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
    private JTextField TTranT = new JTextField("");
    
    private JTextArea TExempT_FR = new JTextArea("");
    private JTextArea TExempT_AN = new JTextArea("");

    private JComboBox CBType_FR = new JComboBox();
    private JComboBox CBType_AN = new JComboBox();

    private JButton BSwitch = new JButton("Changer");
    private JButton BFind = new JButton("Traduire");
    private JButton Bajout = new JButton("Ajouter");
    private JButton Bmodifier = new JButton("Modifier");
    private JButton BSupprimer = new JButton("Supprimer");
    private JButton BAnnul = new JButton("Annuler");

    public Admin(String ch) {
        this.setTitle("Dictionnaire");
        this.setSize(600, 500);
        this.setLocationRelativeTo(null);
        this.getContentPane().setLayout(null);
        this.setLocale(java.util.Locale.getDefault());
        this.getContentPane().setBackground(null);

        this.menu1.add(ITran);
        this.menu1.add(IAdd);
        this.menu1.add(IModify);
        this.menu1.add(IDelete);
        this.menu2.add(IImport);
        this.menu2.add(IExport);
        this.menuBar.add(menu1);
        this.menuBar.add(menu2);
        this.menuBar.add(menu3);
        this.setJMenuBar(menuBar);

        LNotif.setBounds(50, 400, 300, 25);
        this.getContentPane().add(LNotif);
        LWell.setBounds(225, 10, 200, 25);
        this.getContentPane().add(LWell);
        LwellT.setBounds(290, 10, 200, 25);
        LwellT.setText(ch);
        LwellT.setForeground(Color.blue);
        this.getContentPane().add(LwellT);
        LFrToAn.setBounds(220, 100, 200, 25);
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
        TTranT.setBounds(420, 150, 100, 25);
        TTranT.setForeground(Color.BLUE);
        this.getContentPane().add(TTranT).setVisible(false);
     
        TExempT_FR.setBounds(50, 240, 170, 100);
        TExempT_FR.setForeground(Color.BLUE);
        this.getContentPane().add(TExempT_FR).setVisible(false);
        TExempT_AN.setBounds(350, 240, 170, 100);
        TExempT_AN.setForeground(Color.BLUE);
        this.getContentPane().add(TExempT_AN).setVisible(false);
        
        CBType_FR.setBounds(120, 180, 100, 25);
        CBType_FR.setForeground(Color.BLUE);
        
        CBType_FR.addItem("Nom"); CBType_FR.addItem("Verbe"); CBType_FR.addItem("Adjectif"); CBType_FR.addItem("Adverbe");
        CBType_FR.addItem("interjection"); CBType_FR.addItem("Préposition"); CBType_FR.addItem("Conjonction"); CBType_FR.addItem("Pronom");
   
        this.getContentPane().add(CBType_FR).setVisible(false);
        
        CBType_AN.setBounds(420, 180, 100, 25);
        CBType_AN.setForeground(Color.BLUE);
        
        CBType_AN.addItem("Noun"); CBType_AN.addItem("Verb"); CBType_AN.addItem("Adjective"); CBType_AN.addItem("Adverb");
        CBType_AN.addItem("Interjection"); CBType_AN.addItem("Preposition"); CBType_AN.addItem("Conjunction"); CBType_AN.addItem("Pronoun");
        
        this.getContentPane().add(CBType_AN).setVisible(false);
        
        BSwitch.setBounds(230, 60, 100, 25);
        BSwitch.setBackground(Color.GRAY);
        BSwitch.setForeground(Color.BLACK);
        this.getContentPane().add(BSwitch);
        BFind.setBounds(230, 150, 100, 25);
        BFind.setBackground(Color.BLUE);
        BFind.setForeground(Color.WHITE);
        this.getContentPane().add(BFind);
        Bajout.setBounds(180, 350, 100, 25);
        Bajout.setBackground(Color.BLUE);
        Bajout.setForeground(Color.WHITE);
        this.getContentPane().add(Bajout).setVisible(false);;
        Bmodifier.setBounds(180, 350, 100, 25);
        Bmodifier.setBackground(Color.BLUE);
        Bmodifier.setForeground(Color.WHITE);
        this.getContentPane().add(Bmodifier).setVisible(false);;
        BSupprimer.setBounds(180, 350, 100, 25);
        BSupprimer.setBackground(Color.BLUE);
        BSupprimer.setForeground(Color.WHITE);
        this.getContentPane().add(BSupprimer).setVisible(false);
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
              if ((Bmodifier.isVisible()==true)||(BSupprimer.isVisible()==true))
                 { BFind.setText("Search");}  
              LTran.setText("Translation : ");
              LExemp_FR.setText("Definition and example");
              LExemp_AN.setText("Definition and example");
              menu3.setText("Print");
              ITran.setText("Translate");
              IAdd.setText("Add");
              IModify.setText("Modify");
              IDelete.setText("Delete");
              Bajout.setText("Add");
              Bmodifier.setText("Modifiy");
              BSupprimer.setText("Delete");
              choix = 1 ;
            }
            else{  
               BSwitch.setText("Changer");
              LWell.setText("Bienvenue");
              LFrToAn.setText("Français ====> Anglais ");
	      LMot.setText("Mot:");
	      BFind.setText("Traduire");
              BAnnul.setText("Annuler");
              if ((Bmodifier.isVisible()==true)||(BSupprimer.isVisible()==true))
                 { BFind.setText("Recherche");}  
              LTran.setText("Traduction : ");
              LExemp_FR.setText("Exemple et définition");
              LExemp_AN.setText("Exemple et définition");
              menu3.setText("Imprimer");
              ITran.setText("Traduire");
              IAdd.setText("Ajouter");
              IModify.setText("Modifier");
              IDelete.setText("Supprimer");
              Bajout.setText("Ajouter");
              Bmodifier.setText("Modifier");
              BSupprimer.setText("Supprimer");
              choix = 0 ;
            
            
            }
             TMot.setText("");
             
             LTranT.setText("");
             TTranT.setText("");
             
             LTypeT_FR.setText("");
             CBType_FR.setSelectedIndex(-1);
	     LExempT_FR.setText("");
             TExempT_FR.setText("");
             LTypeT_AN.setText("");
             CBType_AN.setSelectedIndex(-1);
             LExempT_AN.setText("");
             TExempT_AN.setText("");
           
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
                 if (Bmodifier.isVisible()== true ){
                     TTranT.setText(OT_FR.getAN());
                     CBType_FR.setSelectedItem(OT_FR.getFR_Type());
                     TExempT_FR.setText(OT_FR.getFR_Exemp()); 
                     CBType_FR.setSelectedItem(OT_FR.getAN_Type()); 
                     TExempT_AN.setText(OT_FR.getAN_Exemp()); 
                     LTypeT_FR.setText("");
                     LTypeT_AN.setText("");
                     LTranT.setText("");
                     LExempT_FR.setText("");
                     LExempT_AN.setText("");
                     }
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
                 if (Bmodifier.isVisible()== true ){
                     TTranT.setText(OT_AN.getAN());
                     CBType_FR.setSelectedItem(OT_AN.getFR_Type());
                     TExempT_FR.setText(OT_AN.getFR_Exemp()); 
                     CBType_FR.setSelectedItem(OT_AN.getAN_Type()); 
                     TExempT_AN.setText(OT_AN.getAN_Exemp()); 
                     LTypeT_FR.setText("");
                     LTypeT_AN.setText("");
                     LTranT.setText("");
                     LExempT_FR.setText("");
                     LExempT_AN.setText("");
                     }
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
             TTranT.setText("");
             CBType_FR.setSelectedIndex(-1);
	     CBType_AN.setSelectedIndex(-1);
	     TExempT_FR.setText("");
             TExempT_AN.setText("");
             LTypeT_FR.setText("");
             LTypeT_AN.setText("");
             LTranT.setText("");
             LExempT_FR.setText("");
             LExempT_AN.setText(""); 
             LNotif.setText("");
          }   
      };
        BAnnul.addActionListener (EBAnnul); 
       
 ActionListener EBajout;
      EBajout = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {   TTraduction T = new TTraduction();
              Boolean Notif ;
               if (choix == 0){
                  OTraduction OT_FR = new OTraduction (TMot.getText(),(String)CBType_FR.getSelectedItem(),TExempT_FR.getText(),TTranT.getText(),(String)CBType_AN.getSelectedItem(),TExempT_AN.getText())   ;
                  Notif = T.ADD_Traduction(OT_FR);
               if (Notif==true ){LNotif.setText("Mot Ajoutée"); LNotif.setForeground(Color.GREEN);}
                 else {LNotif.setText("Mot Non Ajoutée"); LNotif.setForeground(Color.RED);}
               }
               else{
                  OTraduction OT_AN = new OTraduction (TTranT.getText(),(String)CBType_AN.getSelectedItem(),TExempT_AN.getText(),TMot.getText(),(String)CBType_FR.getSelectedItem(),TExempT_FR.getText())   ;
                  Notif = T.ADD_Traduction(OT_AN);
               if (Notif==true ){LNotif.setText("Word Added"); LNotif.setForeground(Color.GREEN);}
                 else {LNotif.setText("Mot Not Added"); LNotif.setForeground(Color.RED);}
               }
             
             TMot.setText("");
             TTranT.setText("");
             CBType_FR.setSelectedIndex(-1);
	     CBType_AN.setSelectedIndex(-1);
	     TExempT_FR.setText("");
             TExempT_AN.setText("");
            
          }   
      };
        Bajout.addActionListener (EBajout);
        
        ActionListener EBmodifier;
      EBmodifier = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {   TTraduction T = new TTraduction();
              Boolean Notif ;
               if (choix == 0){
                  OTraduction OT_FR = new OTraduction (TMot.getText(),(String)CBType_FR.getSelectedItem(),TExempT_FR.getText(),TTranT.getText(),(String)CBType_AN.getSelectedItem(),TExempT_AN.getText())   ;
                  Notif = T.Modify_Traduction_FR(OT_FR);
               if (Notif==true ){LNotif.setText("Mot Modifiée"); LNotif.setForeground(Color.GREEN);}
                 else {LNotif.setText("Mot Non Modifiée"); LNotif.setForeground(Color.RED);}
               }
               else{
                  OTraduction OT_AN = new OTraduction (TMot.getText(),(String)CBType_FR.getSelectedItem(),TExempT_FR.getText(),TTranT.getText(),(String)CBType_AN.getSelectedItem(),TExempT_AN.getText())   ;
                   Notif = T.Modify_Traduction_AN(OT_AN);
               if (Notif==true ){LNotif.setText("Word Amended"); LNotif.setForeground(Color.GREEN);}
                 else {LNotif.setText("Mot Not Amended"); LNotif.setForeground(Color.RED);}
               }
             
             TMot.setText("");
             TTranT.setText("");
             CBType_FR.setSelectedIndex(-1);
	     CBType_AN.setSelectedIndex(-1);
	     TExempT_FR.setText("");
             TExempT_AN.setText("");
            
          }   
      };
        Bmodifier.addActionListener (EBmodifier); 
        
         ActionListener EBSupprimer;
      EBSupprimer = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {   TTraduction T = new TTraduction();
              Boolean Notif ;
               if (choix == 0){
                  OTraduction OT_FR = new OTraduction (TMot.getText(),"","","","","")   ;
                  Notif = T.DELETE_Traduction_FR(OT_FR);
               if (Notif==true ){LNotif.setText("Mot Supprimée"); LNotif.setForeground(Color.GREEN);}
                 else {LNotif.setText("Mot Non Supprimée"); LNotif.setForeground(Color.RED);}
               }
               else{
                  OTraduction OT_AN = new OTraduction ("","","",TMot.getText(),"","")   ;
                  Notif = T.DELETE_Traduction_AN(OT_AN);
               if (Notif==true ){LNotif.setText("Word Deleted"); LNotif.setForeground(Color.GREEN);}
                 else {LNotif.setText("Mot Not Deleted"); LNotif.setForeground(Color.RED);}
               }
             TMot.setText("");
             LTypeT_FR.setText("");
             LTypeT_AN.setText("");
             LTranT.setText("");
             LExempT_FR.setText("");
             LExempT_AN.setText("");
          }   
      };
        BSupprimer.addActionListener (EBSupprimer); 
        
            ActionListener EITran;
      EITran = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {        if (choix == 0){BFind.setText("Traduire");}
                   else {BFind.setText("Translate");}
                   LTypeT_FR.setVisible(true);
                   LTypeT_AN.setVisible(true);
                   LTranT.setVisible(true);
                   LExempT_FR.setVisible(true);
                   LExempT_AN.setVisible(true);
                   TTranT.setVisible(false);
                   TExempT_FR.setVisible(false);
                   TExempT_AN.setVisible(false);
                   CBType_FR.setVisible(false);
                   CBType_AN.setVisible(false);
                   BFind.setVisible(true);
                   Bajout.setVisible(false);
                   Bmodifier.setVisible(false);
                   BSupprimer.setVisible(false); 
                   BAnnul.setBounds(230, 350, 100, 25);
          }   
      };
        ITran.addActionListener (EITran); 
        
             ActionListener EIAdd;
      EIAdd = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          { 
                   LTypeT_FR.setVisible(false);
                   LTypeT_AN.setVisible(false);
                   LTranT.setVisible(false);
                   LExempT_FR.setVisible(false);
                   LExempT_AN.setVisible(false);
                   TTranT.setVisible(true);
                   TExempT_FR.setVisible(true);
                   TExempT_AN.setVisible(true);
                   CBType_FR.setVisible(true);
                   CBType_AN.setVisible(true);
                   BFind.setVisible(false);
                   Bajout.setVisible(true);
                   Bmodifier.setVisible(false);
                   BSupprimer.setVisible(false); 
                   BAnnul.setBounds(300, 350, 100, 25);
          }   
      };
        IAdd.addActionListener (EIAdd);
        
             ActionListener EIModify;
      EIModify = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {        if (choix == 0){BFind.setText("Rechercher");}
                   else {BFind.setText("Search");}
                   LTypeT_FR.setVisible(false);
                   LTypeT_AN.setVisible(false);
                   LTranT.setVisible(false);
                   LExempT_FR.setVisible(false);
                   LExempT_AN.setVisible(false);
                   TTranT.setVisible(true);
                   TExempT_FR.setVisible(true);
                   TExempT_AN.setVisible(true);
                   CBType_FR.setVisible(true);
                   CBType_AN.setVisible(true);
                   BFind.setVisible(true);
                   Bajout.setVisible(false);
                   Bmodifier.setVisible(true);
                   BSupprimer.setVisible(false); 
                   BAnnul.setBounds(300, 350, 100, 25);
          }   
      };
        IModify.addActionListener (EIModify);
        
             ActionListener EIDelete;
      EIDelete = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {        if (choix == 0){BFind.setText("Rechercher");}
                  else {BFind.setText("Search");}
                   LTypeT_FR.setVisible(true);
                   LTypeT_AN.setVisible(true);
                   LTranT.setVisible(true);
                   LExempT_FR.setVisible(true);
                   LExempT_AN.setVisible(true);
                   TTranT.setVisible(false);
                   TExempT_FR.setVisible(false);
                   TExempT_AN.setVisible(false);
                   CBType_FR.setVisible(false);
                   CBType_AN.setVisible(false);
                   BFind.setVisible(true);
                   Bajout.setVisible(false);
                   Bmodifier.setVisible(false);
                   BSupprimer.setVisible(true); 
                   BAnnul.setBounds(300, 350, 100, 25);
          }   
      };
        IDelete.addActionListener (EIDelete);
        
             ActionListener EIImport;
      EIImport = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {  
              Import_Export IE = new Import_Export ("Import");
          }   
      };
        IImport.addActionListener (EIImport);
        
             ActionListener EIExport;
      EIExport = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {  Import_Export IE = new Import_Export ("Export");
          }   
      };
        IExport.addActionListener (EIExport);
       
               ActionListener EMPrint;
      EMPrint = new ActionListener () 
      { @Override
          public void actionPerformed (ActionEvent e)
          {  
          }   
      };
        menu3.addActionListener (EMPrint);
        
        this.setVisible(true);
    }

}
