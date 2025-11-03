package service;

import model.Ks55324Polaznik;
import javax.persistence.*;
import java.util.List;

public class PolaznikService {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("JPASkolaStranihJezika");

    private EntityManager em() {
        return emf.createEntityManager();
    }

    public List<Ks55324Polaznik> listAll() {
        EntityManager em = em();
        try {
            return em.createQuery("SELECT p FROM Ks55324Polaznik p", Ks55324Polaznik.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public void save(Ks55324Polaznik p) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(p);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void deleteById(int id) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Ks55324Polaznik p = em.find(Ks55324Polaznik.class, id);
            if (p != null) em.remove(p);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public boolean deleteByEmail(String email) {
        Ks55324Polaznik p = findByEmail(email);
        if (p == null) return false;
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Ks55324Polaznik ref = em.merge(p);
            em.remove(ref);
            tx.commit();
            return true;
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Ks55324Polaznik findByEmail(String email) {
        EntityManager em = em();
        try {
            return em.createQuery(
                    "SELECT p FROM Ks55324Polaznik p WHERE p.email = :email",
                    Ks55324Polaznik.class)
                    .setParameter("email", email)
                    .getResultStream()
                    .findFirst()
                    .orElse(null);
        } finally {
            em.close();
        }
    }

    public List<Ks55324Polaznik> listByKursId(int kursId) {
        EntityManager em = em();
        try {
            return em.createQuery(
                    "SELECT p FROM Ks55324Polaznik p " +
                    "JOIN Ks55324Pohadja ph ON ph.id.polaznikId = p.polaznikId " +
                    "WHERE ph.id.kursId = :kid",
                    Ks55324Polaznik.class)
                    .setParameter("kid", kursId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
