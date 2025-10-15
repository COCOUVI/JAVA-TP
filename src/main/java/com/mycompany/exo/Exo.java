package com.mycompany.exo;

import java.util.Scanner;

public class Exo {

    private static final Scanner scanner = new Scanner(System.in);

    public static int fato(int n) {
        if (n == 0) {
            return 1;
        }
        return n * fato(n - 1);
    }

    public static boolean Verifyentry(int nbr) {
        return nbr >= 0;
    }

    public static boolean Continue() {
        System.out.println("Voulez-vous continuer ? Oui / Non");
        String response = scanner.nextLine();
        while (!response.equalsIgnoreCase("Oui") && !response.equalsIgnoreCase("Non")) {
            System.out.println("Répondez par Oui ou Non");
            response = scanner.nextLine();
        }
        if (response.equalsIgnoreCase("Oui")) {
            return true;
        } else {
            System.out.println("Terminé");
            return false;
        }
    }

    public static int entryNumber() {
        System.out.println("Entrez un nombre :");
        int nbr_input = scanner.nextInt();
        // Consommer le retour à la ligne resté dans le buffer
        scanner.nextLine();
        
        while (!Verifyentry(nbr_input)) {
            System.out.print("Entrez un nombre positif : ");
            nbr_input = scanner.nextInt();
            scanner.nextLine(); // encore ici pour éviter le même problème
        }
        return nbr_input;
    }

    public static void showresult(int res) {
        System.out.println("La factorielle de " + res + " est : " + fato(res));
    }

    public static void main(String[] args) {
        int number_facto = entryNumber();
        showresult(number_facto);

        while (Continue()) {
            number_facto = entryNumber();
            showresult(number_facto);
        }

        scanner.close();
    }
}
