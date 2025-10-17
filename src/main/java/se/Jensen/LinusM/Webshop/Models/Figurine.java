package se.Jensen.LinusM.Webshop.Models;

public class Figurine extends Product {
    private String material;

    public Figurine(String title, int articleNumber, double price, String description, String material) {
        super(title, articleNumber, price, description);
        this.material = material;


    }


    @Override
    public void category() {
        System.out.println("category: Collectible : Figurine  ");
    }

    public static Figurine createFigurine(UI ui, ProductManager productManager) {
        ui.info("Fyll i produktinformationen");

        String title = ui.prompt("Titel");
        int articleNumber = productManager.promptUniqueArticleNumber(ui);
        double price = ProductManager.promptDouble(ui, "Price");
        String description = ui.prompt("Beskrivning");
        String material = ui.prompt("Material");


        return new Figurine(title, articleNumber, price, description, material);
    }


    @Override
    public String toFileString() {
        return "Figurine;" + getTitle() + ";" + getArticleNumber() + ";"
                + getPrice() + ";" + getDescription() + ";" + material;
    }


    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }


}
