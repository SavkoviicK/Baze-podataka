-- === KS55324 - SKOLA STRANIH JEZIKA  ===

-- Bezbedno brisanje
DROP TABLE IF EXISTS ks55324_provera;
DROP TABLE IF EXISTS ks55324_pohadja;
DROP TABLE IF EXISTS ks55324_kurs_predavac;
DROP TABLE IF EXISTS ks55324_kurs;
DROP TABLE IF EXISTS ks55324_predavac;
DROP TABLE IF EXISTS ks55324_polaznik;
DROP TABLE IF EXISTS ks55324_nivo;

-- NIV0 (A1, A2, B1, ...)
CREATE TABLE ks55324_nivo (
  nivo_id       INT AUTO_INCREMENT PRIMARY KEY,
  oznaka        VARCHAR(10) NOT NULL UNIQUE
) ENGINE=InnoDB;

-- POLAZNIK
CREATE TABLE ks55324_polaznik (
  polaznik_id   INT AUTO_INCREMENT PRIMARY KEY,
  ime           VARCHAR(60)  NOT NULL,
  prezime       VARCHAR(60)  NOT NULL,
  email         VARCHAR(120) NULL UNIQUE,
  telefon       VARCHAR(30)  NULL
) ENGINE=InnoDB;

-- PREDAVAC
CREATE TABLE ks55324_predavac (
  predavac_id   INT AUTO_INCREMENT PRIMARY KEY,
  ime           VARCHAR(60)  NOT NULL,
  prezime       VARCHAR(60)  NOT NULL,
  email         VARCHAR(120) NULL UNIQUE
) ENGINE=InnoDB;

-- KURS (svaki kurs pripada tacno jednom nivou)
CREATE TABLE ks55324_kurs (
  kurs_id         INT AUTO_INCREMENT PRIMARY KEY,
  naziv           VARCHAR(120) NOT NULL,
  datum_pocetka   DATE         NOT NULL,
  datum_zavrsetka DATE         NOT NULL,
  nivo_id         INT          NOT NULL,
  CONSTRAINT fk_kurs_nivo
    FOREIGN KEY (nivo_id)
    REFERENCES ks55324_nivo(nivo_id)
    ON UPDATE CASCADE
    ON DELETE CASCADE
) ENGINE=InnoDB;

-- KURS <-> PREDAVAC (ManyToMany)
CREATE TABLE ks55324_kurs_predavac (
  kurs_id      INT NOT NULL,
  predavac_id  INT NOT NULL,
  PRIMARY KEY (kurs_id, predavac_id),
  CONSTRAINT fk_kp_kurs
    FOREIGN KEY (kurs_id)
    REFERENCES ks55324_kurs(kurs_id)
    ON UPDATE CASCADE
    ON DELETE CASCADE,
  CONSTRAINT fk_kp_predavac
    FOREIGN KEY (predavac_id)
    REFERENCES ks55324_predavac(predavac_id)
    ON UPDATE CASCADE
    ON DELETE CASCADE
) ENGINE=InnoDB;

-- POHADJA (KURS <-> POLAZNIK, ManyToMany)
CREATE TABLE ks55324_pohadja (
  kurs_id       INT NOT NULL,
  polaznik_id   INT NOT NULL,
  datum_upisa   DATE NULL,
  PRIMARY KEY (kurs_id, polaznik_id),
  CONSTRAINT fk_poh_kurs
    FOREIGN KEY (kurs_id)
    REFERENCES ks55324_kurs(kurs_id)
    ON UPDATE CASCADE
    ON DELETE CASCADE,
  CONSTRAINT fk_poh_polaznik
    FOREIGN KEY (polaznik_id)
    REFERENCES ks55324_polaznik(polaznik_id)
    ON UPDATE CASCADE
    ON DELETE CASCADE
) ENGINE=InnoDB;

-- PROVERA ZNANJA (identifikuje je polaznik+kurs+datum_vreme)
CREATE TABLE ks55324_provera (
  kurs_id        INT NOT NULL,
  polaznik_id    INT NOT NULL,
  datum_vreme    DATETIME NOT NULL,
  rezultat       DECIMAL(5,2) NOT NULL,
  PRIMARY KEY (kurs_id, polaznik_id, datum_vreme),
  CONSTRAINT fk_prov_pohadja
    FOREIGN KEY (kurs_id, polaznik_id)
    REFERENCES ks55324_pohadja(kurs_id, polaznik_id)
    ON UPDATE CASCADE
    ON DELETE CASCADE
) ENGINE=InnoDB;

-- Indeksi
CREATE INDEX idx_kurs_nivo ON ks55324_kurs(nivo_id);
CREATE INDEX idx_poh_polaznik ON ks55324_pohadja(polaznik_id);
CREATE INDEX idx_provera_datum ON ks55324_provera(datum_vreme);

-- ======= SEED PODACI (za brzo testiranje) =======
INSERT INTO ks55324_nivo (oznaka) VALUES
  ('A1'), ('A2'), ('B1'), ('B2'), ('C1'), ('C2');

INSERT INTO ks55324_polaznik (ime, prezime, email, telefon) VALUES
  ('Ana','Jovic','ana.jovic@example.com','060-111-111'),
  ('Marko','Ilic','marko.ilic@example.com','060-222-222');

INSERT INTO ks55324_predavac (ime, prezime, email) VALUES
  ('Luca','Rossi','luca.rossi@example.com'),
  ('Maria','Bianchi','maria.bianchi@example.com');

INSERT INTO ks55324_kurs (naziv, datum_pocetka, datum_zavrsetka, nivo_id) VALUES
  ('Italijanski jezik', '2025-10-01', '2026-01-31', 1),  -- A1
  ('Italijanski jezik', '2025-09-15', '2025-12-20', 2),  -- A2
  ('Italijanski jezik', '2025-10-01', '2026-01-31', 3),  -- B1
  ('Italijanski jezik', '2025-10-01', '2026-01-31', 4),  -- B2
  ('Italijanski jezik', '2025-10-01', '2026-01-31', 5),  -- C1
  ('Italijanski jezik', '2025-10-01', '2026-01-31', 6),  -- C2
  ('Engleski jezik', '2025-10-01', '2026-01-31', 1),  -- A1
  ('Engleski jezik', '2025-09-15', '2025-12-20', 2), -- A2
  ('Engleski jezik', '2025-10-01', '2026-01-31', 3),  -- B1
  ('Engleski jezik', '2025-10-01', '2026-01-31', 4),  -- B2
  ('Engleski jezik', '2025-10-01', '2026-01-31', 5),  -- C1
  ('Engleski jezik', '2025-10-01', '2026-01-31', 6),  -- C2
  ('Spanski jezik', '2025-10-01', '2026-01-31', 1),  -- A1
  ('Spanski jezik', '2025-09-15', '2025-12-20', 2), -- A2
  ('Spanski jezik', '2025-10-01', '2026-01-31', 3),  -- B1
  ('Spanski jezik', '2025-10-01', '2026-01-31', 4),  -- B2
  ('Spanski jezik', '2025-10-01', '2026-01-31', 5),  -- C1
  ('Spanski jezik', '2025-10-01', '2026-01-31', 6);  -- C2

  
INSERT INTO ks55324_kurs_predavac (kurs_id, predavac_id) VALUES
  (1,1), (1,2), (2,2);

INSERT INTO ks55324_pohadja (kurs_id, polaznik_id, datum_upisa) VALUES
  (1,1,'2025-10-01'),
  (1,2,'2025-10-02'),
  (2,1,'2025-09-15');

INSERT INTO ks55324_provera (kurs_id, polaznik_id, datum_vreme, rezultat) VALUES
  (1,1,'2025-11-10 10:00:00', 88.5),
  (1,1,'2025-12-15 10:00:00', 92.0),
  (1,2,'2025-11-10 12:00:00', 74.0);
