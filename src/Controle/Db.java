package Controle;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Baut die Datenbankverbindung aus db.properties auf (liegt nicht im Repository).
 * Vorlage: db.properties.example
 */
public final class Db {
    private Db() {}

    public static Connection connect() throws SQLException {
        Properties p = new Properties();
        try (InputStream in = new FileInputStream(System.getProperty("db.datei", "db.properties"))) {
            p.load(in);
        } catch (IOException e) {
            throw new SQLException("db.properties fehlt: Vorlage db.properties.example kopieren", e);
        }
        return DriverManager.getConnection(p.getProperty("url"), p.getProperty("user"), p.getProperty("password"));
    }

    static void fehler(String text) {
        javax.swing.JOptionPane.showMessageDialog(null, text);
    }
}
