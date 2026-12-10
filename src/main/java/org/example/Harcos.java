package org.example;

public class Harcos extends JatekosKarakter implements Karakter {

    public Harcos(String nev) {
        super(nev);
    }

    @Override
    public void bemutatkozik() {
        System.out.println("A nevem" + nev);
    }

    @Override
    public void tamad() {
        System.out.println(nev + "támad lándzsával!");
    }
}
