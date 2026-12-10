package org.example;

public class Main {
    public static void main(String[] args) {
        Karakter[] karakterek = {
                new Harcos("Kübli"),
                new Varazslo("Gründi"),
                new Ijasz("Legolás"),
                new Sarkany("Smaug Dezső")
        };

        for (Karakter karakter : karakterek) {
            karakter.bemutatkozik();
            karakter.tamad();

            if(karakter instanceof VarazslasraKepes){
                System.out.print(" --- ");
                AbstractKarakter ak = (AbstractKarakter) karakter;
                System.out.print(ak.getNev());
                System.out.println(" tud varázsolni!");
            }
        }
    }
}