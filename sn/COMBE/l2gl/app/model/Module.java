package s.COMBE.l2gl.app.model;

import java.util.Objects;


 //Identité métier = code uniquement

public class Module implements Affichable, Identifiable {

    private final String code;
    private final String libelle;

    public Module(String code, String libelle) {
        if (code == null || code.isBlank())
            throw new IllegalArgumentException("Code invalide");
        if (libelle == null || libelle.isBlank())
            throw new IllegalArgumentException("Libelle invalide");

        this.code = code;
        this.libelle = libelle;
    }

    public String getCode() { return code; }

    @Override
    public String afficher() {
        return code + " - " + libelle;
    }

    @Override
    public String identifiant() {
        return code;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Module)) return false;
        Module m = (Module) o;
        return Objects.equals(code, m.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
//Héritage = “est un”
//
//Interface = “sait faire”