package com.messagerie.messagerieapp.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Map;

public class JPAUtil {

    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("messageriePU", connexion());

    // Les accès à la base viennent de l'environnement, jamais du code.
    static Map<String, String> connexion() {
        return Map.of(
                "jakarta.persistence.jdbc.url",
                Env.lire("DB_URL", "jdbc:mysql://localhost:3306/messagerie_db"),
                "jakarta.persistence.jdbc.user", Env.lire("DB_USERNAME", "root"),
                "jakarta.persistence.jdbc.password", Env.lire("DB_PASSWORD", ""));
    }

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    public static void shutdown() {
        if (emf != null) emf.close();
    }
}
