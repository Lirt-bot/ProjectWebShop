package se.Jensen.LinusM.Webshop.Models;

import javax.swing.*;


public class Joption implements UI {
    @Override
    public String prompt(String message) {
        return JOptionPane.showInputDialog(message);
    }

    @Override
    public void info(String message) {
        JOptionPane.showMessageDialog(null, message);
    }

    @Override
    public String menu(String titel, String[] alternativText) {
        Object choice = JOptionPane.showInputDialog(
                null,
                "Välj ett alternativ:",
                titel,
                JOptionPane.QUESTION_MESSAGE,
                null,
                alternativText,
                alternativText[0]
        );

        if (choice == null) return String.valueOf(alternativText.length);


        for (int i = 0; i < alternativText.length; i++) {
            if (alternativText[i].equals(choice)) {
                return String.valueOf(i + 1);
            }
        }

        return String.valueOf(alternativText.length);
    }

}