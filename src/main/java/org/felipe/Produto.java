package org.felipe;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Produto {
    private int id;
    private String title;
    private String description;
    private double discountPercentage;
    private String brand;
    private double price;
    private int stock;
    private String category;
    private double rating;
    private List<String> tags;
    private String sku;
    // O campo 'weight' e todos os futuros campos desconhecidos serão ignorados.

    public Produto() {}

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public double getDiscountPercentage() {
        return discountPercentage;
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public String getCategory() {
        return category;
    }

    public double getRating() {
        return rating;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getSku() {
        return sku;
    }
}