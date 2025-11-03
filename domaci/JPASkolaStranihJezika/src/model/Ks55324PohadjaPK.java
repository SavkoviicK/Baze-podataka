package model;

import java.io.Serializable;
import javax.persistence.*;

@Embeddable
public class Ks55324PohadjaPK implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "kurs_id")
    private int kursId;

    @Column(name = "polaznik_id")
    private int polaznikId;

    public Ks55324PohadjaPK() {}

    public int getKursId() {
        return kursId;
    }

    public void setKursId(int kursId) {
        this.kursId = kursId;
    }

    public int getPolaznikId() {
        return polaznikId;
    }

    public void setPolaznikId(int polaznikId) {
        this.polaznikId = polaznikId;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Ks55324PohadjaPK)) return false;
        Ks55324PohadjaPK that = (Ks55324PohadjaPK) other;
        return kursId == that.kursId && polaznikId == that.polaznikId;
    }

    @Override
    public int hashCode() {
        int prime = 31;
        int hash = 17;
        hash = hash * prime + kursId;
        hash = hash * prime + polaznikId;
        return hash;
    }
    
    @Override
    public String toString() {
        return "Ks55324PohadjaPK[kursId=" + kursId + 
               ", polaznikId=" + polaznikId + "]";
    }
}
