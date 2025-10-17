package se.Jensen.LinusM.Webshop.Models;

public class Poster extends Product {

    public Poster(String title, int articleNumber, double price, String description) {
        super(title, articleNumber, price, description);
    }

    @Override
    public void category() {
        System.out.println("Category: Decoration : Poster");

    }

    public static Poster createPoster(UI ui, ProductManager productManager) {
        ui.info("Fyll i produktinformationen");
        String title = ui.prompt("Titel");
        int articleNumber = productManager.promptUniqueArticleNumber(ui);
        double price = ProductManager.promptDouble(ui, "Price");
        String description = ui.prompt("Beskrivning");


        return new Poster(title, articleNumber, price, description);
    }


    @Override
    public String toFileString() {
        return "Poster;" + getTitle() + ";" + getArticleNumber() + ";"
                + getPrice() + ";" + getDescription();
    }


}
