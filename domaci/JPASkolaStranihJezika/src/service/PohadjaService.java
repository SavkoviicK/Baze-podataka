package service;

import model.Ks55324Pohadja;
import model.Ks55324PohadjaPK;

import javax.persistence.*;

public class PohadjaService {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("JPASkolaStranihJezika"); // ime iz tvog persistence.xml

    private EntityManager em() {
        return emf.createEntityManager();
    }

    public boolean existsByIds(int kursId, int polaznikId) {
        EntityManager em = em();
        try {
            Long cnt = em.createQuery(
                "SELECT COUNT(p) FROM Ks55324Pohadja p " +
                "WHERE p.id.kursId = :kid AND p.id.polaznikId = :pid", Long.class)
                .setParameter("kid", kursId)
                .setParameter("pid", polaznikId)
                .getSingleResult();
            return cnt != null && cnt > 0;
        } finally {
            em.close();
        }
    }

    public void save(Ks55324Pohadja entity) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(entity);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void delete(Ks55324PohadjaPK id) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Ks55324Pohadja ref = em.find(Ks55324Pohadja.class, id);
            if (ref != null) em.remove(ref);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Ks55324Pohadja findById(Ks55324PohadjaPK id) {
        EntityManager em = em();
        try {
            return em.find(Ks55324Pohadja.class, id);
        } finally {
            em.close();
        }
    }

    // NOVO: poziva ga FrmUpisNaKurs
    public boolean upisiPolaznikaNaKurs(int polaznikId, int kursId) {
        if (existsByIds(kursId, polaznikId)) {
            return false; // već upisan
        }
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Ks55324PohadjaPK pk = new Ks55324PohadjaPK();
            pk.setKursId(kursId);
            pk.setPolaznikId(polaznikId);

            Ks55324Pohadja ph = new Ks55324Pohadja();
            ph.setId(pk);

            em.persist(ph);
            tx.commit();
            return true;
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
