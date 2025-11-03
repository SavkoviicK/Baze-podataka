package model;

import java.io.Serializable;
import javax.persistence.*;
import java.util.List;

@Entity
@Table(name="ks55324_nivo")
@NamedQuery(name="Ks55324Nivo.findAll", query="SELECT k FROM Ks55324Nivo k")
public class Ks55324Nivo implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="nivo_id")
	private int nivoId;

	private String oznaka;

	@OneToMany(mappedBy="ks55324Nivo")
	private List<Ks55324Kurs> ks55324Kurs;

	public Ks55324Nivo() {
	}

	public int getNivoId() {
		return this.nivoId;
	}

	public void setNivoId(int nivoId) {
		this.nivoId = nivoId;
	}

	public String getOznaka() {
		return this.oznaka;
	}

	public void setOznaka(String oznaka) {
		this.oznaka = oznaka;
	}

	public List<Ks55324Kurs> getKs55324Kurs() {
		return this.ks55324Kurs;
	}

	public void setKs55324Kurs(List<Ks55324Kurs> ks55324Kurs) {
		this.ks55324Kurs = ks55324Kurs;
	}

	public Ks55324Kurs addKs55324Kur(Ks55324Kurs ks55324Kur) {
		getKs55324Kurs().add(ks55324Kur);
		ks55324Kur.setKs55324Nivo(this);

		return ks55324Kur;
	}

	public Ks55324Kurs removeKs55324Kur(Ks55324Kurs ks55324Kur) {
		getKs55324Kurs().remove(ks55324Kur);
		ks55324Kur.setKs55324Nivo(null);

		return ks55324Kur;
	}
	
	@Override
	public String toString() {
		return "Ks55324Nivo[id=" + nivoId + ", oznaka=" + (oznaka != null ? oznaka : "") + "]";
	}

}