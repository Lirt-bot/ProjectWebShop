package se.Jensen.LinusM.Webshop.Models;

import java.util.Scanner;

public class Scan implements UI {

    Scanner val = new Scanner(System.in);

    @Override
    public String prompt(String message) {
        System.out.println(message + ": ");

        return val.nextLine();
    }

    @Override
    public void info(String message) {
        System.out.println(message);
        val.nextLine();
    }

    @Override
    public String menu(String titel, String[] alternativ) {
        System.out.println("\n==== " + titel + " ====");
        for (int i = 0; i < alternativ.length; i++) {
            System.out.println((i + 1) + ". " + alternativ[i]);
        }

        return val.nextLine().trim();

    }


}
