package main;

import service.PolaznikService;
import model.Ks55324Polaznik;

public class TestPolaznikService {
    public static void main(String[] args) {
        PolaznikService service = new PolaznikService();

        for (Ks55324Polaznik p : service.listAll()) {
            System.out.println(p.getIme() + " " + p.getPrezime());
        }
    }
}
