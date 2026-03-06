package sn.COMBE.l2gl.app;

import sn.COMBE.l2gl.app.model.*;

public class Main {

    public static void main(String[] args) {

        Etudiant e1 = new Etudiant("Ali","ali@mail.com","2024-001");
        Etudiant e2 = new Etudiant("Fatou","fatou@mail.com","2024-002");

        Enseignant ens = new Enseignant("Prof","prof@mail.com","ENS01");

        System.out.println(e1.carte());
        System.out.println();

        Personne p = new Etudiant("Test","test@mail.com","2024-003");

        System.out.println(p.identite());

        // p.identite("X"); // NE COMPILE PAS

        Module m1 = new Module("JAVA","Programmation Java");
        Module m2 = new Module("POO","Programmation Objet");

        Affichable[] elements = new Affichable[3];

        elements[0] = e1;
        elements[1] = m1;
        elements[2] = m2;

        for(Affichable a : elements){
            System.out.println(a.afficher());
        }

        Note n1 = new Note(e1,m1,15);
        Note n2 = new Note(e2,m1,8);
        Note n3 = new Note(e1,m2,12);

        System.out.println(n1.mention());
        System.out.println(n2.mention());
        System.out.println(n3.mention());

        Duo<Module,Double> d1 = new Duo<>(m1,15.0);

        System.out.println(d1);

        String[] tab = {"A","B","C"};

        System.out.println(TableauxUtils.indexOf(tab,"B"));

        Registre<Etudiant> reg = new Registre<>(10);

        reg.ajouter(e1);
        reg.ajouter(e2);

        System.out.println(reg.chercherParId("2024-001").getNom());
    }
}
//Surcharge (overload) permet décider à la compilation (signature)
//
//Redéfinition (override) permet de décider à l’exécution (objet réel)