
package com.mycompany.tiendaonlinederopa2.Decorator;

import com.mycompany.tiendaonlinederopa2.DiscountManager.Component;


// Comando para agregar un producto
public class AddProductCommand implements Command {
    private Component product;

    public AddProductCommand(Component product) {
        this.product = product;
    }

    @Override
    public void ejecutar() {
        System.out.println("Producto agregado: " + product.getDescription());
    }
}

