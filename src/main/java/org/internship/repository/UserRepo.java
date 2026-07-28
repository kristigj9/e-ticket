package org.internship.repository;

import jakarta.persistence.EntityManager;
import org.internship.entity.User;

import java.util.List;

public class UserRepo {

    private final EntityManager em;

    public UserRepo(EntityManager em) {
        this.em = em;
    }

    public void create(User user) {
        em.getTransaction().begin();
        em.persist(user);
        em.getTransaction().commit();
    }

    public User findById(Long id) {
        return em.find(User.class, id);
    }

    public List<User> findAll() {
        return em.createQuery("FROM User", User.class).getResultList();
    }

    public void update(User user) {
        em.getTransaction().begin();
        em.merge(user);
        em.getTransaction().commit();
    }

    public void delete(Long id) {

        User user = findById(id);

        if (user != null) {
            em.getTransaction().begin();
            em.remove(user);
            em.getTransaction().commit();
        }
    }

    public User findByUsername(String username) {

        return em.createQuery(
                        "FROM User u WHERE u.username = :username",
                        User.class)
                .setParameter("username", username)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }
}