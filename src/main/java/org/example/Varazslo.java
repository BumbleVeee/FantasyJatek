package org.example;

public class Varazslo extends JatekosKarakter implements Karakter, VarazslasraKepes{

    public Varazslo(String nev) {
        super(nev);
    }

    @Override
    public void bemutatkozik() {
        System.out.println("A nevem" + nev);
    }

    @Override
    public void tamad() {
        System.out.println(nev + "támad varázslattal!");
    }
}
