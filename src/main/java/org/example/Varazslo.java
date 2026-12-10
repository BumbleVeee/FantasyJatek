package org.example;

public class Varazslo extends JatekosKarakter implements VarazslasraKepes{

    public Varazslo(String nev) {
        super(nev);
    }

    @Override
    public void tamad() {
        System.out.println(" " + super.getNev() + " tűzlabdát varázsol!!");
    }
}
