/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Entity;

/**
 *
 * @author Bayrem
 */
public class OAdmin {
    private String Login ;
    private String Password ;

    public OAdmin(String Login, String Password) {
        this.Login = Login;
        this.Password = Password;
    }

    public String getLogin() {
        return Login;
    }

    public void setLogin(String Login) {
        this.Login = Login;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public boolean equals(OAdmin o) {
        return (Login.equals(o.Login))&&(Password.equals(o.Password)) ;
    }
    
}
