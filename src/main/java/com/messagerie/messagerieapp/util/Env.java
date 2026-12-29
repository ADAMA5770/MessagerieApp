package com.messagerie.messagerieapp.util;

/** Lit un réglage dans les variables d'environnement, avec une valeur par défaut. */
public final class Env {

    private Env() {}

    public static String lire(String nom, String defaut) {
        String valeur = System.getenv(nom);
        return valeur == null || valeur.isBlank() ? defaut : valeur;
    }
}
