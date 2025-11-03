# Skola stranih jezika (JPA/Hibernate + MySQL)

## Zahtevi
- Java 17+
- Eclipse 2024-09
- MySQL 8.x
- Hibernate 5.3.x (JPA 2.2)
- MySQL Connector/J 8.x

## Baza
Sema: ks55324_skola

1) Kreiranje seme:
```sql
CREATE DATABASE IF NOT EXISTS ks55324_skola CHARACTER SET utf8mb4;
USE ks55324_skola;
```

## Validacije i UX

- FrmPolaznikCRUD:
  - Ime i prezime su obavezni (poruka ako su prazni).
  - Jednostavna provera email-a (mora da sadrzi '@' ako je unet).
  - Brisanje zahteva selekciju polaznika i potvrdu (Yes/No).

- FrmUpisNaKurs:
  - Potrebno izabrati i polaznika i kurs.
  - Sprecen dupli upis na isti kurs (prikazuje se informativna poruka).

- FrmPrikazPolaznikaKursa:
  - Ako kurs nema polaznike, prikazuje se informativna poruka.

## Pokretanje

1) Importovati projekat u Eclipse (File -> Import -> Existing Projects into Workspace).
2) Proveriti da su dodati JAR fajlovi za Hibernate i MySQL connector (u Project Properties -> Java Build Path).
3) Pokrenuti MySQL server i kreirati bazu prema create.sql i seed.sql.
4) U Eclipse-u pokrenuti glavni prozor aplikacije:
   - File -> Run As -> Java Application
   - Izabrati klasu: ui.MainWindow

