package sn.COMBE.l2gl.app.model;

/*
 Identité métier = numeroSomme uniquement
 */
public class Enseignant extends Personne {

    private final String numeroSomme;

    public Enseignant(String nom, String email, String numeroSomme) {
        super(nom, email);

        if (numeroSomme == null || numeroSomme.isBlank()) {
            throw new IllegalArgumentException("NumeroSomme invalide");
        }

        this.numeroSomme = numeroSomme;
    }

    @Override
    public String role() {
        return "ENSEIGNANT";
    }
}