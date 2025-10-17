package se.Jensen.LinusM.Webshop.Models;

public interface UI {
    String prompt(String message);

    void info(String message);

    String menu(String titel, String[] alternativ);

}
