package org.example;

public class Sarkany extends NemJatekosKarakter implements VarazslasraKepes{
    public Sarkany(String nev) {
        super(nev);
    }

    @Override
    public void tamad() {
        System.out.println(" " + super.getNev() + " lángot fúj!");
    }
}
