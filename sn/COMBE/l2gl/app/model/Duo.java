package sn.COMBE.l2gl.app.model;

import java.util.Objects;

public final class Duo<A,B>{

    private final A a;
    private final B b;

    public Duo(A a,B b){

        if(a == null || b == null)
            throw new IllegalArgumentException("Valeur null");

        this.a = a;
        this.b = b;
    }

    public A getA(){
        return a;
    }

    public B getB(){
        return b;
    }

    @Override
    public String toString(){
        return "(" + a + "," + b + ")";
    }

    @Override
    public boolean equals(Object o){

        if(this == o) return true;

        if(!(o instanceof Duo)) return false;

        Duo<?,?> d = (Duo<?,?>) o;

        return Objects.equals(a,d.a) && Objects.equals(b,d.b);
    }

    @Override
    public int hashCode(){
        return Objects.hash(a,b);
    }
}
//Mini-conclusion

//Les génériques permettent d’éviter les cast et les erreurs de type.
        //Avec Object, il faudrait convertir manuellement les types.