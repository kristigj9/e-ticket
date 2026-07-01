package org.internship.repository;

import jakarta.persistence.EntityManager;
import org.internship.entity.User;

import java.util.List;

public class UserRepo {

    public static void create(EntityManager em, User user) {
        em.getTransaction().begin();
        em.persist(user);
        em.getTransaction().commit();
    }

    public static User findById(EntityManager em, Long id) {
        return em.find(User.class, id);
    }

    public static List<User> findAll(EntityManager em) {
        return em.createQuery("FROM User", User.class).getResultList();
    }

    public static void update(EntityManager em, User user) {
        em.getTransaction().begin();
        em.merge(user);
        em.getTransaction().commit();
    }

    public static void delete(EntityManager em, Long id) {

        User user = em.find(User.class, id);

        if (user != null) {
            em.getTransaction().begin();
            em.remove(user);
            em.getTransaction().commit();
        }
    }

    public static User findByUsername(EntityManager em, String username) {

        return em.createQuery(
                        "FROM User u WHERE u.username = :username", User.class)
                .setParameter("username", username)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }
}