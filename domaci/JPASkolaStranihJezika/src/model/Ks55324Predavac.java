package model;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;

@Entity
@Table(name="ks55324_predavac")
@NamedQuery(name="Ks55324Predavac.findAll", query="SELECT k FROM Ks55324Predavac k")
public class Ks55324Predavac implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="predavac_id")
	private int predavacId;

	private String email;

	private String ime;

	private String prezime;

	@ManyToMany
	@JoinTable(
		name="ks55324_kurs_predavac"
		, joinColumns={
			@JoinColumn(name="predavac_id")
			}
		, inverseJoinColumns={
			@JoinColumn(name="kurs_id")
			}
		)
	private List<Ks55324Kurs> ks55324Kurs;

	public Ks55324Predavac() {
	}

	public int getPredavacId() {
		return this.predavacId;
	}

	public void setPredavacId(int predavacId) {
		this.predavacId = predavacId;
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

	public List<Ks55324Kurs> getKs55324Kurs() {
		return this.ks55324Kurs;
	}

	public void setKs55324Kurs(List<Ks55324Kurs> ks55324Kurs) {
		this.ks55324Kurs = ks55324Kurs;
	}
	
	@Override
	public String toString() {
		return "Ks55324Predavac[id=" + predavacId + 
		       ", ime=" + (ime != null ? ime : "") + 
		       ", prezime=" + (prezime != null ? prezime : "") + 
		       (email != null ? ", email=" + email : "") + "]";
	}

}