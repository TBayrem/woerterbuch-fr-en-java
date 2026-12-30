# Wörterbuch Französisch ↔ Englisch (Java Swing, Oracle)

**Projektseite mit Prototyp zum Ausprobieren:** https://tbayrem.github.io/woerterbuch-fr-en-java/

Desktop-Wörterbuch mit Suche in beide Richtungen, Wortart und Beispielsätzen, einem geschützten Admin-Bereich zur Pflege der Einträge sowie Import und Export des Wortschatzes. Hochschulprojekt aus meiner Licence in Wirtschaftsinformatik (ISG Tunis), 2026 überarbeitet.

*English: French–English desktop dictionary in Java Swing with an Oracle database. Two-way lookup with part of speech and example sentences, an admin area to maintain entries, and file import/export. Originally a university project, refactored in 2026.*

## Funktionen

| Bereich | Umsetzung |
|---|---|
| Suche | Wort auf Französisch oder Englisch eingeben, Übersetzung mit Wortart und Beispielsatz in beiden Sprachen |
| Admin | Anmeldung, Einträge anlegen, ändern und löschen, jeweils von der französischen oder englischen Seite aus |
| Import/Export | Gesamten Wortschatz als Datei sichern und in eine andere Datenbank laden |

## Aufbau (Boundary – Control – Entity)

- `src/Boundry/` – Oberflächen: `Accueil` (Start und Anmeldung), `User` (Suche), `Admin` (Pflege), `Import_Export`
- `src/Controle/` – Zugriff auf Datenbank und Dateien: `TTraduction`, `TAdmin`, `Db`, `EFile`, `IFile`
- `src/Entity/` – Datenobjekte `OTraduction`, `OAdmin`
- `db/schema.sql` – Tabellen `TRADUCTION` und `ADMIN` mit zwei Beispieleinträgen
- `docs/` – Projektseite mit Browser-Prototyp

## Starten

```bash
# Oracle XE mit db/schema.sql anlegen, dann:
cp db.properties.example db.properties   # URL, Benutzer, Passwort eintragen
javac -encoding UTF-8 -d out $(find src -name '*.java')
java -cp out:ojdbc8.jar FrToAn.FrToAn
```

Alternativ das Projekt in NetBeans öffnen (`nbproject/`).

## Überarbeitung 2026

- **SQL-Injection behoben:** alle Abfragen nutzen jetzt `PreparedStatement` statt zusammengesetzter Strings, auch die Anmeldung
- **Änderungen korrekt ausgeführt:** `executeUpdate` statt `executeQuery` für Einfügen, Ändern und Löschen; Rückgabewert zeigt, ob eine Zeile betroffen war
- **Import korrigiert:** Die alte Schleife las jedes Objekt doppelt und übersprang damit jeden zweiten Eintrag
- **Export korrigiert:** Die Datei wird jetzt geschlossen, vorher konnte sie leer bleiben
- Zugangsdaten aus dem Code in `db.properties` ausgelagert, Tabellenschema ergänzt, kompilierte Dateien entfernt

## Offene Punkte

- Passwörter liegen im Schema noch im Klartext; richtig wäre ein Hash mit Salt
- Meldungen der Oberfläche sind weiterhin auf Französisch
