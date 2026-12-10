package org.example;

public class Sarkany implements Karakter, VarazslasraKepes{
    private String nev;

    public Sarkany(String nev) {
        this.nev = nev;
    }

    public String getNev() {
        return nev;
    }

    @Override
    public void bemutatkozik() {
        System.out.println("Az én nevem" + nev + "!");
    }

    @Override
    public void tamad() {
        System.out.println(nev + "lángot fúj!");
    }
}
