
package com.mycompany.tiendaonlinederopa2.Decorator;

import com.mycompany.tiendaonlinederopa2.DiscountManager.Component;



// Comando para eliminar un producto
public class RemoveProductCommand implements Command {
    private Component product;

    public RemoveProductCommand(Component product) {
        this.product = product;
    }

    @Override
    public void ejecutar() {
        System.out.println("Producto eliminado: " + product.getDescription());
    }
}

