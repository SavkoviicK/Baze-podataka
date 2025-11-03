package service;

import model.Ks55324Kurs;

import javax.persistence.*;
import java.util.List;

public class KursService {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("JPASkolaStranihJezika"); 

    private EntityManager em() {
        return emf.createEntityManager();
    }

    // umesto KursRepo

    public List<Ks55324Kurs> findByNivoId(int nivoId) {
        EntityManager em = em();
        try {
            return em.createQuery(
                    "SELECT k FROM Ks55324Kurs k WHERE k.ks55324Nivo.nivoId = :nid",
                    Ks55324Kurs.class)
                    .setParameter("nid", nivoId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public List<Ks55324Kurs> findAllOrdered() {
        EntityManager em = em();
        try {
            return em.createQuery(
                    "SELECT k FROM Ks55324Kurs k ORDER BY k.naziv ASC, k.kursId ASC",
                    Ks55324Kurs.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    // === CRUD ===

    public List<Ks55324Kurs> listAll() {
        EntityManager em = em();
        try {
            return em.createQuery(
                "SELECT k FROM Ks55324Kurs k LEFT JOIN FETCH k.ks55324Nivo " +
                "ORDER BY k.naziv ASC, k.ks55324Nivo.nivoId ASC",
                Ks55324Kurs.class
            ).getResultList();
        } finally {
            em.close();
        }
    }


    public Ks55324Kurs findById(int id) {
        EntityManager em = em();
        try {
            return em.find(Ks55324Kurs.class, id);
        } finally {
            em.close();
        }
    }

    public Ks55324Kurs save(Ks55324Kurs k) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(k);
            tx.commit();
            return k;
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Ks55324Kurs update(Ks55324Kurs k) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Ks55324Kurs merged = em.merge(k);
            tx.commit();
            return merged;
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
            Ks55324Kurs ref = em.find(Ks55324Kurs.class, id);
            if (ref != null) em.remove(ref);
            tx.commit();
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }
}
