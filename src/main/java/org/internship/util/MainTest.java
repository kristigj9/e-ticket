package org.internship.util;

import jakarta.persistence.EntityManager;
import org.internship.util.HibernateUtil;

public class MainTest {

    public static void main(String[] args) {

        EntityManager em = HibernateUtil.getEntityManager();

        try {
            // këtu thërret services
        } finally {
            em.close();
            HibernateUtil.shutdown();
        }
    }
}