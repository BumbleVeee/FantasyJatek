package org.example;

public class Ijasz extends JatekosKarakter {

    public Ijasz(String nev) {
        super(nev);
    }

    @Override
    public void tamad() {
        System.out.println(" " + super.getNev() + " íjjal lő!");
    }
}
