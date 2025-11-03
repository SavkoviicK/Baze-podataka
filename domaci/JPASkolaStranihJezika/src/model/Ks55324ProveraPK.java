package model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Embeddable
public class Ks55324ProveraPK implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "kurs_id")
    private int kursId;

    @Column(name = "polaznik_id")
    private int polaznikId;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "datum_vreme", nullable = false)
    private Date datumVreme;

    public Ks55324ProveraPK() {}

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

    public Date getDatumVreme() {
        return datumVreme;
    }

    public void setDatumVreme(Date datumVreme) {
        this.datumVreme = datumVreme;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof Ks55324ProveraPK)) return false;
        Ks55324ProveraPK that = (Ks55324ProveraPK) other;
        return kursId == that.kursId &&
               polaznikId == that.polaznikId &&
               datumVreme.equals(that.datumVreme);
    }

    @Override
    public int hashCode() {
        int prime = 31;
        int hash = 17;
        hash = hash * prime + kursId;
        hash = hash * prime + polaznikId;
        hash = hash * prime + datumVreme.hashCode();
        return hash;
    }
    
    @Override
    public String toString() {
        return "Ks55324ProveraPK[kursId=" + kursId +
               ", polaznikId=" + polaznikId +
               ", datumVreme=" + datumVreme + "]";
    }
}
