package se.Jensen.LinusM.Webshop.Models;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

public class ProductManager {


    private List<Product> products = new ArrayList<>();

    public void addProduct(Product p) {
        products.add(p);
    }

    public List<Product> getProducts() {

        return products;
    }

    public Product findArticleNumber(UI ui) {

        while (true) {
            String inputString = ui.prompt("Skriv in artikelnummer (eller 'avbryt' för att gå tillbaka):");

            if (inputString.equalsIgnoreCase("avbryt")) {
                return null;
            }

            try {
                int input = Integer.parseInt(inputString);

                for (Product p : products) {
                    if (p.getArticleNumber() == input) {
                        return p;
                    }
                }
                ui.info("Ingen produkt med det artikelnumret. Försök igen.");

            } catch (NumberFormatException e) {
                ui.info("Du måste skriva ett heltal. Försök igen.");
            }
        }
    }

    public void searchProduct(UI ui) {
        Product found = findArticleNumber(ui);

        if (found != null) {

            String message = "=== Produktinformation ===\n" +
                    "Titel: " + found.getTitle() + "\n" +
                    "Artikelnummer: " + found.getArticleNumber() + "\n" +
                    "Pris: " + found.getPrice() + " kr\n" +
                    "Beskrivning: " + found.getDescription();

            ui.info(message);
        } else {
            ui.info("Ingen produkt med det artikelnumret.");
        }
    }

    public void listAllProducts(UI ui) {

        if (products.isEmpty()) {
            ui.info("Inga produkter finns att visa.");
            return;
        }

        StringBuilder sb = new StringBuilder();
        for (Product p : products) {
            sb.append("Namn: ").append(p.getTitle()).append("\n")
                    .append("Artikelnr: ").append(p.getArticleNumber()).append("\n")
                    .append("Pris: ").append(p.getPrice()).append(" kr\n")
                    .append("Beskrivning: ").append(p.getDescription()).append("\n")
                    .append("-------------\n");
        }

        ui.info(sb.toString());
    }

    public Product fromFileString(String line) {
        String[] parts = line.split(";");
        String type = parts[0];

        switch (type) {
            case "Figurine" -> {
                String title = parts[1];
                int articleNumber = Integer.parseInt(parts[2]);
                double price = Double.parseDouble(parts[3]);
                String description = parts[4];
                String material = parts[5];
                return new Figurine(title, articleNumber, price, description, material);
            }
            case "Poster" -> {
                String title = parts[1];
                int articleNumber = Integer.parseInt(parts[2]);
                double price = Double.parseDouble(parts[3]);
                String description = parts[4];
                return new Poster(title, articleNumber, price, description);
            }
            case "Manga" -> {
                String title = parts[1];
                int articleNumber = Integer.parseInt(parts[2]);
                double price = Double.parseDouble(parts[3]);
                String description = parts[4];
                return new Manga(title, articleNumber, price, description);
            }
        }

        return null;
    }

    public void loadFromFile(String filename) {
        Path file = Path.of(filename);

        if (!Files.exists(file)) {
            System.out.println("Filen finns inte, inga produkter att ladda.");
            return;
        }

        try {
            List<String> lines = Files.readAllLines(file);
            for (String line : lines) {
                Product p = fromFileString(line);
                if (p != null) {
                    products.add(p);
                }
            }
        } catch (IOException e) {
            System.err.println("Fel vid läsning: " + e.getMessage());
        }
    }


    public void appendProductToFile(String filename, Product p) {
        Path file = Path.of(filename);
        String toWrite = p.toFileString() + "\n";

        try {
            Files.writeString(
                    file,
                    toWrite,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            System.err.println("Fel vid append: " + e.getMessage());
        }
    }

    public void addAndSave(Product p, String filename) {
        addProduct(p);
        appendProductToFile(filename, p);
    }

    public void loadAndList(String filename, UI ui) {
        loadFromFile(filename);
        listAllProducts(ui);
    }

    public int promptUniqueArticleNumber(UI ui) {
        loadFromFile("products.txt");
        int articleNumber;
        while (true) {
            try {
                articleNumber = Integer.parseInt(ui.prompt("Artikelnummer"));
                boolean exists = false;
                for (Product p : getProducts()) {
                    if (p.getArticleNumber() == articleNumber) {
                        exists = true;
                        ui.info("Det här artikelnumret finns redan, välj ett annat.");
                        break;
                    }
                }
                if (!exists) break;
            } catch (NumberFormatException e) {
                ui.info("Skriv ett heltal för artikelnummer.");
            }
        }
        return articleNumber;
    }

    public static double promptDouble(UI ui, String message) {
        double value;
        while (true) {
            try {
                value = Double.parseDouble(ui.prompt(message));
                break;
            } catch (NumberFormatException e) {
                ui.info("Fel format skriv ett giltigt tal");
            }
        }
        return value;
    }


}





