package service;

import model.Ks55324Provera;
import model.Ks55324ProveraPK;

import javax.persistence.*;
import java.util.List;

public class ProveraService {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("JPASkolaStranihJezika");

    private EntityManager em() {
        return emf.createEntityManager();
    }

    // kao sto bi radio Repo, ali direktno preko EM

    public List<Ks55324Provera> listAll() {
        EntityManager em = em();
        try {
            return em.createQuery("SELECT p FROM Ks55324Provera p", Ks55324Provera.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public Ks55324Provera findById(Ks55324ProveraPK id) {
        EntityManager em = em();
        try {
            return em.find(Ks55324Provera.class, id);
        } finally {
            em.close();
        }
    }

    public Ks55324Provera save(Ks55324Provera entity) {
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

    public Ks55324Provera update(Ks55324Provera entity) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Ks55324Provera merged = em.merge(entity);
            tx.commit();
            return merged;
        } catch (RuntimeException e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void deleteById(Ks55324ProveraPK id) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Ks55324Provera ref = em.find(Ks55324Provera.class, id);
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
