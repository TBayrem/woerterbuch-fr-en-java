/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package Controle;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import Entity.OAdmin ;
/**
 *
 * @author Bayrem
 */

public class TAdmin {
    private Connection c;

    public TAdmin() {
        try {
            c = Db.connect();
        } catch (SQLException e) {
            Db.fehler("Fehler bei der Verbindung zur Datenbank");
        }
    }

    /** Prüft Login und Passwort per PreparedStatement (früher anfällig für SQL-Injection). */
    public Boolean Find_Admin(OAdmin a) {
        if (c == null) return false;
        try (PreparedStatement ps = c.prepareStatement("select 1 from ADMIN where LOGIN = ? and PASSWORD = ?")) {
            ps.setString(1, a.getLogin());
            ps.setString(2, a.getPassword());
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException ex) {
            Db.fehler("Fehler bei der Verbindung zur Datenbank");
            return false;
        }
    }
}
