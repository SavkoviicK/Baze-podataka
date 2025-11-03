package service;

import model.Ks55324Predavac;

import javax.persistence.*;
import java.util.List;

public class PredavacService {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("JPASkolaStranihJezika"); 

    private EntityManager em() {
        return emf.createEntityManager();
    }

    public List<Ks55324Predavac> listAll() {
        EntityManager em = em();
        try {
            return em.createQuery("SELECT p FROM Ks55324Predavac p", Ks55324Predavac.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public Ks55324Predavac findById(int id) {
        EntityManager em = em();
        try {
            return em.find(Ks55324Predavac.class, id);
        } finally {
            em.close();
        }
    }

    public Ks55324Predavac save(Ks55324Predavac entity) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(entity);
            tx.commit();
            return entity;
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Ks55324Predavac update(Ks55324Predavac entity) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Ks55324Predavac merged = em.merge(entity);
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
            Ks55324Predavac ref = em.find(Ks55324Predavac.class, id);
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
