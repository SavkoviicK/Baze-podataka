package main;

import model.Ks55324Polaznik;
import service.PolaznikService;

public class TestUnosPolaznika {
    public static void main(String[] args) {
        PolaznikService service = new PolaznikService();

        Ks55324Polaznik p = new Ks55324Polaznik();
        p.setIme("Jelena");
        p.setPrezime("Petrovic");
        p.setEmail("jelena.petrovic@example.com");
        p.setTelefon("064123456");

        service.save(p);

        System.out.println("Novi polaznik unet u bazu.");
    }
}
