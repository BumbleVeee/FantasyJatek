package org.example;

public class Harcos extends JatekosKarakter {

    public Harcos(String nev) {
        super(nev);
    }

    @Override
    public void tamad(){
        System.out.println(" " + super.getNev() + " fejszével támad!");
    }
}
