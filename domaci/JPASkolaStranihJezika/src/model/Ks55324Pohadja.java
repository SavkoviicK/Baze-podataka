package model;

import java.io.Serializable;
import javax.persistence.*;

@Entity
@Table(name = "ks55324_pohadja")
@NamedQuery(name = "Ks55324Pohadja.findAll", query = "SELECT k FROM Ks55324Pohadja k")
public class Ks55324Pohadja implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private Ks55324PohadjaPK id; // sadrzi kurs_id i polaznik_id

    // KURS (kolona je deo PK → read-only u ovim relacijama)
    @ManyToOne
    @JoinColumn(name = "kurs_id", insertable = false, updatable = false)
    private Ks55324Kurs ks55324Kurs;

    // POLAZNIK (kolona je deo PK → read-only u ovim relacijama)
    @ManyToOne
    @JoinColumn(name = "polaznik_id", insertable = false, updatable = false)
    private Ks55324Polaznik ks55324Polaznik;

    public Ks55324Pohadja() {}

    public Ks55324PohadjaPK getId() { return this.id; }
    public void setId(Ks55324PohadjaPK id) { this.id = id; }

    public Ks55324Kurs getKs55324Kurs() { return this.ks55324Kurs; }
    public void setKs55324Kurs(Ks55324Kurs ks55324Kurs) { this.ks55324Kurs = ks55324Kurs; }

    public Ks55324Polaznik getKs55324Polaznik() { return this.ks55324Polaznik; }
    public void setKs55324Polaznik(Ks55324Polaznik ks55324Polaznik) { this.ks55324Polaznik = ks55324Polaznik; }
    
    @Override
    public String toString() {
        return "Ks55324Pohadja[id=" + (id != null ? id.toString() : "null") + "]";
    }
}
