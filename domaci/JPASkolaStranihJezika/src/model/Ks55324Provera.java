package model;

import java.io.Serializable;
import java.math.BigDecimal;
import javax.persistence.*;

@Entity
@Table(name = "ks55324_provera")
@NamedQuery(name = "Ks55324Provera.findAll", query = "SELECT k FROM Ks55324Provera k")
public class Ks55324Provera implements Serializable {
    private static final long serialVersionUID = 1L;

    @EmbeddedId
    private Ks55324ProveraPK id;

    @Column(nullable = false, precision = 5, scale = 2)
    private BigDecimal rezultat;

    // Veza ka POHADJA (kompozitni FK: kurs_id + polaznik_id).
    // Kolone su vec u @EmbeddedId, zato su insertable/updateable = false ovde
    @ManyToOne
    @JoinColumns({
        @JoinColumn(name = "kurs_id", referencedColumnName = "kurs_id", insertable = false, updatable = false),
        @JoinColumn(name = "polaznik_id", referencedColumnName = "polaznik_id", insertable = false, updatable = false)
    })
    private Ks55324Pohadja ks55324Pohadja;

    public Ks55324Provera() {
    }

    public Ks55324ProveraPK getId() {
        return this.id;
    }

    public void setId(Ks55324ProveraPK id) {
        this.id = id;
    }

    public BigDecimal getRezultat() {
        return this.rezultat;
    }

    public void setRezultat(BigDecimal rezultat) {
        this.rezultat = rezultat;
    }

    public Ks55324Pohadja getKs55324Pohadja() {
        return this.ks55324Pohadja;
    }

    public void setKs55324Pohadja(Ks55324Pohadja ks55324Pohadja) {
        this.ks55324Pohadja = ks55324Pohadja;
    }
    
    @Override
    public String toString() {
        return "Ks55324Provera[id=" + (id != null ? id.toString() : "null") +
               ", rezultat=" + (rezultat != null ? rezultat : "null") + "]";
    }
}
