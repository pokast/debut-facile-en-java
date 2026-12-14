package com.zerofiltre.parkingbot;

public class ParkingBot {

    /**
     * Ceci est la fonction principale d'un programme JAVA
     * @param args
     */
    public static void main(String[] args) {
        sayHello(args);

    }

    private static void sayHello(String[] args) {
        String welcomeMessage = "Hello "+ args[0] + " , bienvenue au Parking Zerofilter";
        String services = "Nous offrons les services suivants: Gardinage, laverie... ";
        String warning = "Depechez-vous d'entrer car il n'y aura bientot plus de place";
        System.out.println(welcomeMessage);
        System.out.println(services);
        System.out.println(warning.toUpperCase());
    }
}
