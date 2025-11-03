package model;

import java.io.Serializable;
import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name="ks55324_kurs")
@NamedQuery(name="Ks55324Kurs.findAll", query="SELECT k FROM Ks55324Kurs k")
public class Ks55324Kurs implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="kurs_id")
	private int kursId;

	@Temporal(TemporalType.DATE)
	@Column(name="datum_pocetka")
	private Date datumPocetka;

	@Temporal(TemporalType.DATE)
	@Column(name="datum_zavrsetka")
	private Date datumZavrsetka;

	private String naziv;

	@ManyToOne
	@JoinColumn(name="nivo_id")
	private Ks55324Nivo ks55324Nivo;

	@ManyToMany(mappedBy="ks55324Kurs")
	private List<Ks55324Predavac> ks55324Predavacs;

	@OneToMany(mappedBy="ks55324Kurs")
	private List<Ks55324Pohadja> ks55324Pohadjas;

	public Ks55324Kurs() {
	}

	public int getKursId() {
		return this.kursId;
	}

	public void setKursId(int kursId) {
		this.kursId = kursId;
	}

	public Date getDatumPocetka() {
		return this.datumPocetka;
	}

	public void setDatumPocetka(Date datumPocetka) {
		this.datumPocetka = datumPocetka;
	}

	public Date getDatumZavrsetka() {
		return this.datumZavrsetka;
	}

	public void setDatumZavrsetka(Date datumZavrsetka) {
		this.datumZavrsetka = datumZavrsetka;
	}

	public String getNaziv() {
		return this.naziv;
	}

	public void setNaziv(String naziv) {
		this.naziv = naziv;
	}

	public Ks55324Nivo getKs55324Nivo() {
		return this.ks55324Nivo;
	}

	public void setKs55324Nivo(Ks55324Nivo ks55324Nivo) {
		this.ks55324Nivo = ks55324Nivo;
	}

	public List<Ks55324Predavac> getKs55324Predavacs() {
		return this.ks55324Predavacs;
	}

	public void setKs55324Predavacs(List<Ks55324Predavac> ks55324Predavacs) {
		this.ks55324Predavacs = ks55324Predavacs;
	}

	public List<Ks55324Pohadja> getKs55324Pohadjas() {
		return this.ks55324Pohadjas;
	}

	public void setKs55324Pohadjas(List<Ks55324Pohadja> ks55324Pohadjas) {
		this.ks55324Pohadjas = ks55324Pohadjas;
	}

	public Ks55324Pohadja addKs55324Pohadja(Ks55324Pohadja ks55324Pohadja) {
		getKs55324Pohadjas().add(ks55324Pohadja);
		ks55324Pohadja.setKs55324Kurs(this);

		return ks55324Pohadja;
	}

	public Ks55324Pohadja removeKs55324Pohadja(Ks55324Pohadja ks55324Pohadja) {
		getKs55324Pohadjas().remove(ks55324Pohadja);
		ks55324Pohadja.setKs55324Kurs(null);

		return ks55324Pohadja;
	}
	
	@Override
	public String toString() {
		return "Ks55324Kurs[id=" + kursId +
		       ", naziv=" + (naziv != null ? naziv : "") +
		       (datumPocetka != null ? ", pocetak=" + datumPocetka : "") +
		       (datumZavrsetka != null ? ", kraj=" + datumZavrsetka : "") + "]";
	}

}