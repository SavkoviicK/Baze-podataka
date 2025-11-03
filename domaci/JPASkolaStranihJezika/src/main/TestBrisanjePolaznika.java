package main;

import service.PolaznikService;
import model.Ks55324Polaznik;

public class TestBrisanjePolaznika {
    public static void main(String[] args) {
        PolaznikService service = new PolaznikService();

        System.out.println("Pre brisanja:");
        for (Ks55324Polaznik p : service.listAll()) {
            System.out.println(" - " + p.getPolaznikId() + " " + p.getIme() + " " + p.getPrezime() + " " + p.getEmail());
        }

        boolean ok = service.deleteByEmail("jelena.petrovic@example.com");
        System.out.println("Brisanje po email: " + (ok ? "uspesno" : "nema takvog polaznika"));

        System.out.println("Posle brisanja:");
        for (Ks55324Polaznik p : service.listAll()) {
            System.out.println(" - " + p.getPolaznikId() + " " + p.getIme() + " " + p.getPrezime() + " " + p.getEmail());
        }
    }
}
