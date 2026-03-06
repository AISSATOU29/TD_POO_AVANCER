package sn.COMBE.l2gl.app.model;

public class TableauxUtils {

    public static <T> int indexOf(T[] tab, T cible){

        if(tab == null) return -1;

        for(int i=0;i<tab.length;i++){

            if(cible == null){

                if(tab[i] == null)
                    return i;

            }else{

                if(cible.equals(tab[i]))
                    return i;

            }

        }

        return -1;
    }

}
//Mini-conclusion
//
//T est un paramètre de type, pas un vrai type concret.
//Le compilateur remplace T par le type réel lors de l’utilisation.