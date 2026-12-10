package org.example;

public abstract class AbstractKarakter implements Karakter {

    private String nev;

    public AbstractKarakter(String nev) {
        this.nev = nev;
    }

    public String getNev() {
        return nev;
    }

    @Override
    public void bemutatkozik (){
        System.out.print(nev + " vagyok.");
    }
}
