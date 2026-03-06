package sn.COMBE.l2gl.app.model;

public class Registre<T extends Identifiable> {

    private final T[] elements;

    private int taille;

    @SuppressWarnings("unchecked")
    public Registre(int capacite){

        elements = (T[]) new Identifiable[capacite];
        // cast contrôlé car Java ne permet pas new T[]
    }

    public void ajouter(T e){

        if(e == null)
            throw new IllegalArgumentException("Element null");

        for(int i=0;i<taille;i++){

            if(elements[i].identifiant().equals(e.identifiant()))
                throw new IllegalArgumentException("Doublon d'identite");

        }

        elements[taille++] = e;
    }

    public T chercherParId(String id){

        for(int i=0;i<taille;i++){

            if(elements[i].identifiant().equals(id))
                return elements[i];

        }

        return null;
    }

    public int taille(){
        return taille;
    }
}
//Mini-conclusion
//
//T extends Identifiable garantit que tous les objets ont un identifiant unique.
//On refuse les doublons pour maintenir une cohérence métier.