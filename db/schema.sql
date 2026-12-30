-- Tabellen für das Wörterbuch (Oracle)
CREATE TABLE TRADUCTION (
  FR        VARCHAR2(100) PRIMARY KEY,  -- französisches Wort
  TYPEF     VARCHAR2(30),               -- Wortart (nom, verbe, adjectif …)
  EXEMPLEF  VARCHAR2(400),              -- Beispielsatz Französisch
  AN        VARCHAR2(100) NOT NULL UNIQUE, -- englisches Wort
  TYPEA     VARCHAR2(30),               -- Wortart Englisch
  EXEMPLEA  VARCHAR2(400)               -- Beispielsatz Englisch
);

CREATE TABLE ADMIN (
  LOGIN     VARCHAR2(50) PRIMARY KEY,
  PASSWORD  VARCHAR2(100) NOT NULL       -- im Original im Klartext; heute nur als Hash speichern
);

INSERT INTO TRADUCTION VALUES ('maison','nom','La maison est grande.','house','noun','The house is big.');
INSERT INTO TRADUCTION VALUES ('apprendre','verbe','J''aime apprendre.','to learn','verb','I like to learn.');
