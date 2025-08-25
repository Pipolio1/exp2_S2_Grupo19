
package com.mycompany.tiendaonlinederopa2.Product;

import com.mycompany.tiendaonlinederopa2.DiscountManager.Component;


// Clase concreta que representa un producto en la tienda
public class Product implements Component {
    private String description;
    private double price;

    public Product(String description, double price) {
        this.description = description;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }


    @Override
    public String getDescription() {
        return description;
    }
}


