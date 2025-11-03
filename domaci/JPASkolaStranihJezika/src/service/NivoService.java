package service;

import model.Ks55324Nivo;

import javax.persistence.*;
import java.util.List;

public class NivoService {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("JPASkolaStranihJezika"); 

    private EntityManager em() {
        return emf.createEntityManager();
    }

    public List<Ks55324Nivo> listAll() {
        EntityManager em = em();
        try {
            return em.createQuery("SELECT n FROM Ks55324Nivo n", Ks55324Nivo.class)
                     .getResultList();
        } finally {
            em.close();
        }
    }

    public Ks55324Nivo findById(int id) {
        EntityManager em = em();
        try {
            return em.find(Ks55324Nivo.class, id);
        } finally {
            em.close();
        }
    }

    public Ks55324Nivo save(Ks55324Nivo entity) {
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

    public Ks55324Nivo update(Ks55324Nivo entity) {
        EntityManager em = em();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Ks55324Nivo merged = em.merge(entity);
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
            Ks55324Nivo ref = em.find(Ks55324Nivo.class, id);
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
