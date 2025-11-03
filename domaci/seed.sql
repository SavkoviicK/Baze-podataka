-- SEED PODACI — koristi INSERT IGNORE da ne duplira ako vec postoji
SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 1;

-- ==== NIVO ====
INSERT IGNORE INTO ks55324_nivo (nivo_id, oznaka) VALUES
(1, 'A1'), (2, 'A2'), (3, 'B1'), (4, 'B2'), (5, 'C1'), (6, 'C2');

-- ==== PREDAVAC ====
INSERT IGNORE INTO ks55324_predavac (predavac_id, ime, prezime, email) VALUES
(1, 'Milena', 'Ristic', 'milena.ristic@skola.com'),
(2, 'Nikola', 'Popovic', 'nikola.popovic@skola.com');

-- ==== KURS ====
INSERT IGNORE INTO ks55324_kurs (kurs_id, naziv, datum_pocetka, datum_zavrsetka, nivo_id) VALUES
(1, 'Engleski A2 - jesen', '2025-09-15', '2025-12-15', 2),
(2, 'Italijanski B1 - jesen', '2025-09-20', '2025-12-20', 3),
(3, 'Spanski A1 - jesen' , '2025-10-15','2025-12-15',1);

-- ==== POLAZNIK ====
INSERT IGNORE INTO ks55324_polaznik (polaznik_id, ime, prezime, email, telefon) VALUES
(1, 'Ana',   'Jovic',  'ana.jovic@example.com',   '060111222'),
(2, 'Marko', 'Ilic',   'marko.ilic@example.com',  '061333444'),
(3, 'Jelena','Petrovic','jelena.petrovic@example.com','064123456');

-- ==== KURS_PREDAVAC (M:N) ====
INSERT IGNORE INTO ks55324_kurs_predavac (kurs_id, predavac_id) VALUES
(1, 1), (2, 2);

-- ==== POHADJA (M:N) ====
INSERT IGNORE INTO ks55324_pohadja (kurs_id, polaznik_id, datum_upisa) VALUES
(1, 1, '2025-09-15'),
(1, 2, '2025-09-15'),
(2, 2, '2025-09-20');

-- ==== PROVERA ====
INSERT IGNORE INTO ks55324_provera (polaznik_id, kurs_id, datum_vreme, rezultat) VALUES
(1, 1, '2025-10-10 10:00:00', 85.00),
(2, 1, '2025-10-10 10:00:00', 72.50),
(2, 2, '2025-11-05 11:30:00', 78.00);
