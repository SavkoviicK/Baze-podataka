package test;

import javax.persistence.EntityManager;
import util.PersistenceUtil;

public class TestKonekcija {
    public static void main(String[] args) {
        try {
            EntityManager em = PersistenceUtil.getEntityManager();
            System.out.println("Konekcija uspesno uspostavljena!");
            em.close();
        } finally {
            PersistenceUtil.close();
        }
    }
}
