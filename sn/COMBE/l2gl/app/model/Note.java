package sn.COMBE.l2gl.app.model;

import java.util.Objects;


//Identité = (matricule, code module)


public class Note {

    private final Etudiant etudiant;
    private final Module module;

    private double valeur;

    public Note(Etudiant e, Module m, double valeur){

        if(e == null || m == null)
            throw new IllegalArgumentException("Etudiant ou module null");

        if(valeur < 0 || valeur > 20)
            throw new IllegalArgumentException("Note invalide");

        this.etudiant = e;
        this.module = m;
        this.valeur = valeur;
    }

    public void setValeur(double valeur){

        if(valeur < 0 || valeur > 20)
            throw new IllegalArgumentException("Note invalide");

        this.valeur = valeur;
    }

    public boolean estValidee(){
        return valeur >= 10;
    }

    public String mention(){

        if(valeur < 10) return "Ajourné";
        if(valeur < 12) return "Passable";
        if(valeur < 14) return "Assez bien";
        if(valeur < 16) return "Bien";

        return "Très bien";
    }

    @Override
    public boolean equals(Object o){

        if(this == o) return true;

        if(!(o instanceof Note)) return false;

        Note n = (Note) o;

        return Objects.equals(etudiant.getMatricule(),n.etudiant.getMatricule())
                && Objects.equals(module.getCode(),n.module.getCode());
    }

    @Override
    public int hashCode(){
        return Objects.hash(etudiant.getMatricule(),module.getCode());
    }
}

//Mini-conclusion

//La classe garantit deux invariants :

        //Une note est toujours entre 0 et 20
        //Une note est toujours liée à un étudiant et un module