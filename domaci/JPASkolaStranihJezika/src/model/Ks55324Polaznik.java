package model;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;

@Entity
@Table(name="ks55324_polaznik")
@NamedQuery(name="Ks55324Polaznik.findAll", query="SELECT k FROM Ks55324Polaznik k")
public class Ks55324Polaznik implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="polaznik_id")
	private int polaznikId;

	private String email;

	private String ime;

	private String prezime;

	private String telefon;

	@OneToMany(mappedBy="ks55324Polaznik")
	private List<Ks55324Pohadja> ks55324Pohadjas;

	public Ks55324Polaznik() {
	}

	public int getPolaznikId() {
		return this.polaznikId;
	}

	public void setPolaznikId(int polaznikId) {
		this.polaznikId = polaznikId;
	}

	public String getEmail() {
		return this.email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getIme() {
		return this.ime;
	}

	public void setIme(String ime) {
		this.ime = ime;
	}

	public String getPrezime() {
		return this.prezime;
	}

	public void setPrezime(String prezime) {
		this.prezime = prezime;
	}

	public String getTelefon() {
		return this.telefon;
	}

	public void setTelefon(String telefon) {
		this.telefon = telefon;
	}

	public List<Ks55324Pohadja> getKs55324Pohadjas() {
		return this.ks55324Pohadjas;
	}

	public void setKs55324Pohadjas(List<Ks55324Pohadja> ks55324Pohadjas) {
		this.ks55324Pohadjas = ks55324Pohadjas;
	}

	public Ks55324Pohadja addKs55324Pohadja(Ks55324Pohadja ks55324Pohadja) {
		getKs55324Pohadjas().add(ks55324Pohadja);
		ks55324Pohadja.setKs55324Polaznik(this);

		return ks55324Pohadja;
	}

	public Ks55324Pohadja removeKs55324Pohadja(Ks55324Pohadja ks55324Pohadja) {
		getKs55324Pohadjas().remove(ks55324Pohadja);
		ks55324Pohadja.setKs55324Polaznik(null);

		return ks55324Pohadja;
	}
	
	@Override
	public String toString() {
		return "Ks55324Polaznik[id=" + polaznikId + 
		       ", ime=" + (ime != null ? ime : "") + 
		       ", prezime=" + (prezime != null ? prezime : "") + 
		       (email != null ? ", email=" + email : "") + "]";
	}

}