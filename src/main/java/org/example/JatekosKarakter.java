package org.example;

public abstract class JatekosKarakter {
    protected String nev;

    public JatekosKarakter(String nev) {
        this.nev = nev;
    }

    public abstract void bemutatkozik();

    public abstract void tamad();
}
