package org.example;

public class Main {
    public static void main(String[] args) {
        Karakter[] karakterek = {
                new Harcos("Kübli"),
                new Varazslo("Grünhelda"),
                new Ijasz("Legolas"),
                new Sarkany("Smaug")
        };

        for (Karakter karakter : karakterek){
            karakter.bemutatkozik();
            karakter.tamad();
        }
    }
}