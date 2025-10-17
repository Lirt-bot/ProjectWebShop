package se.Jensen.LinusM.Webshop.Models;

public class Manga extends Product {


    public Manga(String title, int articleNumber, double price, String description) {
        super(title, articleNumber, price, description);
    }

    @Override
    public void category() {
        System.out.println("category: Literature : manga  ");

    }

    public static Manga createManga(UI ui, ProductManager productManager) {
        ui.info("Fyll i produkt informationen");
        String title = ui.prompt("Titel");
        int articleNumber = productManager.promptUniqueArticleNumber(ui);
        double price = ProductManager.promptDouble(ui, "Price");
        String description = ui.prompt("Beskrivning");


        return new Manga(title, articleNumber, price, description);
    }


    @Override
    public String toFileString() {
        return "Manga;" + getTitle() + ";" + getArticleNumber() + ";"
                + getPrice() + ";" + getDescription();
    }
}


