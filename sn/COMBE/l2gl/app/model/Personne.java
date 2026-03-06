package sn.COMBE.l2gl.app.model;

import java.util.Objects;

public abstract class Personne {

    private final String nom;
    private final String email;

    public Personne(String nom, String email) {
        if (nom == null || nom.isBlank()) {
            throw new IllegalArgumentException("Nom invalide");
        }
        if (email == null || email.isBlank() || !email.contains("@")) {
            throw new IllegalArgumentException("Email invalide");
        }
        this.nom = nom;
        this.email = email;
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }

    public abstract String role();

    public String identite() {
        return nom + " (" + email + ")";
    }

    public final String carte() {
        return "ROLE: " + role() + "\n"
                + "IDENTITE: " + identite() + "\n"
                + "CONTACT: " + getEmail();
    }
}
//Personne est abstract car on ne veut pas créer une personne “générique”.
//On oblige les classes filles à définir role().
//Ça empêche new Personne(...) → ce qui n’aurait pas de sens métier.