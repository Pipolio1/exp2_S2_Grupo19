
package com.mycompany.tiendaonlinederopa2.DiscountManager;

import com.mycompany.tiendaonlinederopa2.Decorator.Decorator;



// Decorador que aplica un descuento por categoría (20%)
public class DescuentoCategoria extends Decorator {
    public DescuentoCategoria(Component component) {
        super(component);
    }

    @Override
    public double getPrice() {
        return component.getPrice() * 0.8;
    }
}

