/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Entity;

import java.io.Serializable;

/**
 *
 * @author Bayrem
 */
public class OTraduction implements Serializable{
    private String FR ;
   private String FR_Type ;
   private String FR_Exemp ;
   private String AN ;
   private String AN_Type ;
   private String AN_Exemp ;


   public OTraduction(String FR, String FR_Type, String FR_Exemp, String AN, String AN_Type, String AN_Exemp) {
        this.FR = FR;
        this.FR_Type = FR_Type;
        this.FR_Exemp = FR_Exemp;
        this.AN = AN;
        this.AN_Type = AN_Type;
        this.AN_Exemp = AN_Exemp;
    }

    public String getFR() {
        return FR;
    }

    public void setFR(String FR) {
        this.FR = FR;
    }

    public String getFR_Type() {
        return FR_Type;
    }

    public void setFR_Type(String FR_Type) {
        this.FR_Type = FR_Type;
    }

    public String getFR_Exemp() {
        return FR_Exemp;
    }

    public void setFR_Exemp(String FR_Exemp) {
        this.FR_Exemp = FR_Exemp;
    }

    public String getAN() {
        return AN;
    }

    public void setAN(String AN) {
        this.AN = AN;
    }

    public String getAN_Type() {
        return AN_Type;
    }

    public void setAN_Type(String AN_Type) {
        this.AN_Type = AN_Type;
    }

    public String getAN_Exemp() {
        return AN_Exemp;
    }

    public void setAN_Exemp(String AN_Exemp) {
        this.AN_Exemp = AN_Exemp;
    }
   
   
}
