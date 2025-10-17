package se.Jensen.LinusM.Webshop.Models;


public class Controller {
    private final ProductManager productManager = new ProductManager();
    private UI ui;

    public void mainMenu() {


        boolean choosingUI = true;
        while (choosingUI) {
            UI temp = new Joption();
            String choice = temp.menu("Välj gränssnitt", Menus.start());

            switch (choice) {
                case "1" -> {
                    ui = new Scan();
                    choosingUI = false;
                }
                case "2" -> {
                    ui = new Joption();
                    choosingUI = false;
                }
                case "3" -> {
                    ui = temp;
                    ui.info("Avslutar programmet...");
                    return;
                }
                default -> temp.info("Ogiltigt val, försök igen.");
            }
        }


        runProductMenu();
    }

    private void runProductMenu() {
        boolean running = true;


        while (running) {
            String choice = ui.menu("Produktmeny", Menus.produktMenuText);

            switch (choice) {
                case "1" -> addProduct();
                case "2" -> productManager.searchProduct(ui);
                case "3" -> productManager.loadAndList("products.txt", ui);
                case "4" -> running = false;
                default -> ui.info("Ogiltigt val, försök igen.");
            }
        }

        ui.info("Du återvänder till huvudmenyn.");
        mainMenu();
    }

    private void addProduct() {
        boolean adding = true;


        while (adding) {

            String choice = ui.menu("Välj produkttyp att lägga till", Menus.produktAlternativ());

            switch (choice) {
                case "1" -> productManager.addAndSave(
                        Manga.createManga(ui, productManager),
                        "products.txt");
                case "2" -> productManager.addAndSave(
                        Figurine.createFigurine(ui, productManager),
                        "products.txt");
                case "3" -> productManager.addAndSave(
                        Poster.createPoster(ui, productManager),
                        "products.txt");
                case "4" -> adding = false;
                default -> ui.info("Ogiltigt val, försök igen.");
            }
        }
    }
}




