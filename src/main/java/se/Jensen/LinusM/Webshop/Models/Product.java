package se.Jensen.LinusM.Webshop.Models;

public abstract class Product {
    private String title;
    private int articleNumber;
    private double price;
    private String description;


    public Product(String title, int articleNumber, double price, String description) {
        this.title = title;
        this.articleNumber = articleNumber;
        this.price = price;
        this.description = description;


    }

    public String getTitle() {
        return title;
    }

    public int getArticleNumber() {
        return articleNumber;
    }

    public double getPrice() {
        return price;
    }

    public String getDescription() {
        return description;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setArticleNumber(int articleNumber) {
        this.articleNumber = articleNumber;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public abstract void category();

    public abstract String toFileString();


}
