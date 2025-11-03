package main;

import service.PolaznikService;
import model.Ks55324Polaznik;

import java.util.List;

public class TestPolaznikRepo {
    public static void main(String[] args) {
        PolaznikService service = new PolaznikService();

        // Test: pronadji sve polaznike
        List<Ks55324Polaznik> polaznici = service.listAll();
        for (Ks55324Polaznik p : polaznici) {
            System.out.println(p);
        }
    }
}