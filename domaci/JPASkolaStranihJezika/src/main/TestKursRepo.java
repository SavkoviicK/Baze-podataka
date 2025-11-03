package main;

import service.KursService;
import model.Ks55324Kurs;
import java.util.List;

public class TestKursRepo {
    public static void main(String[] args) {
        KursService service = new KursService();

        List<Ks55324Kurs> kursevi = service.listAll();
        for (Ks55324Kurs k : kursevi) {
            System.out.println(k); 
        }
    }
}
