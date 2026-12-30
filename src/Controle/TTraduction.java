package Controle;

import Entity.OTraduction;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Zugriff auf die Tabelle TRADUCTION.
 * Überarbeitet 2026: PreparedStatements statt zusammengesetzter SQL-Strings,
 * executeUpdate für Änderungen und korrigierter Import.
 *
 * @author Bayrem
 */
public class TTraduction {
    private Connection c;

    public TTraduction() {
        try {
            c = Db.connect();
        } catch (SQLException e) {
            Db.fehler("Fehler bei der Verbindung zur Datenbank");
        }
    }

    private Boolean find(OTraduction t, String spalte, String wert) {
        if (c == null) return false;
        String sql = "select FR, AN, TYPEF, EXEMPLEF, TYPEA, EXEMPLEA from TRADUCTION where " + spalte + " = ?";
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, wert);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return false;
                t.setFR(rs.getString("FR"));
                t.setAN(rs.getString("AN"));
                t.setFR_Type(rs.getString("TYPEF"));
                t.setFR_Exemp(rs.getString("EXEMPLEF"));
                t.setAN_Type(rs.getString("TYPEA"));
                t.setAN_Exemp(rs.getString("EXEMPLEA"));
                return true;
            }
        } catch (SQLException ex) {
            Db.fehler("Fehler beim Lesen aus der Datenbank");
            return false;
        }
    }

    public Boolean Find_Traduction_FR(OTraduction t) { return find(t, "FR", t.getFR()); }

    public Boolean Find_Traduction_AN(OTraduction t) { return find(t, "AN", t.getAN()); }

    private int update(String sql, String... werte) throws SQLException {
        try (PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < werte.length; i++) ps.setString(i + 1, werte[i]);
            return ps.executeUpdate();
        }
    }

    private Boolean run(String sql, String... werte) {
        if (c == null) return false;
        try {
            return update(sql, werte) > 0;
        } catch (SQLException ex) {
            Db.fehler("Fehler beim Schreiben in die Datenbank");
            return false;
        }
    }

    private static final String INSERT = "insert into TRADUCTION (FR, TYPEF, EXEMPLEF, AN, TYPEA, EXEMPLEA) values (?, ?, ?, ?, ?, ?)";

    public Boolean ADD_Traduction(OTraduction t) {
        return run(INSERT, t.getFR(), t.getFR_Type(), t.getFR_Exemp(), t.getAN(), t.getAN_Type(), t.getAN_Exemp());
    }

    public Boolean Modify_Traduction_FR(OTraduction t) {
        return run("update TRADUCTION set AN = ?, TYPEF = ?, EXEMPLEF = ?, TYPEA = ?, EXEMPLEA = ? where FR = ?",
                t.getAN(), t.getFR_Type(), t.getFR_Exemp(), t.getAN_Type(), t.getAN_Exemp(), t.getFR());
    }

    public Boolean Modify_Traduction_AN(OTraduction t) {
        return run("update TRADUCTION set FR = ?, TYPEF = ?, EXEMPLEF = ?, TYPEA = ?, EXEMPLEA = ? where AN = ?",
                t.getFR(), t.getFR_Type(), t.getFR_Exemp(), t.getAN_Type(), t.getAN_Exemp(), t.getAN());
    }

    public Boolean DELETE_Traduction_FR(OTraduction t) { return run("delete from TRADUCTION where FR = ?", t.getFR()); }

    public Boolean DELETE_Traduction_AN(OTraduction t) { return run("delete from TRADUCTION where AN = ?", t.getAN()); }

    /** Schreibt alle Einträge als serialisierte Objekte in eine Datei. */
    public Boolean Export_Traduction(String pfad) {
        if (c == null) return false;
        EFile f = new EFile(pfad);
        try (PreparedStatement ps = c.prepareStatement("select FR, AN, TYPEF, EXEMPLEF, TYPEA, EXEMPLEA from TRADUCTION");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                f.write_EFile(new OTraduction(rs.getString("FR"), rs.getString("TYPEF"), rs.getString("EXEMPLEF"),
                        rs.getString("AN"), rs.getString("TYPEA"), rs.getString("EXEMPLEA")));
            }
            return true;
        } catch (SQLException ex) {
            Db.fehler("Fehler beim Export");
            return false;
        } finally {
            f.close();
        }
    }

    /** Liest eine Exportdatei und fügt jeden Eintrag ein. Früher wurde jedes zweite Objekt übersprungen. */
    public Boolean Import_Traduction(String pfad) {
        if (c == null) return false;
        IFile f = new IFile(pfad);
        try {
            Object o;
            while ((o = f.write_EFile()) != null) {
                OTraduction t = (OTraduction) o;
                update(INSERT, t.getFR(), t.getFR_Type(), t.getFR_Exemp(), t.getAN(), t.getAN_Type(), t.getAN_Exemp());
            }
            return true;
        } catch (SQLException ex) {
            Db.fehler("Fehler beim Import");
            return false;
        }
    }
}
