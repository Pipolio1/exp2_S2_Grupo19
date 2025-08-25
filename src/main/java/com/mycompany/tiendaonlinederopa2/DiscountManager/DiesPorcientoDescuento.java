
package com.mycompany.tiendaonlinederopa2.DiscountManager;

import com.mycompany.tiendaonlinederopa2.Decorator.Decorator;



// Decorador que aplica un descuento del 10%
public class DiesPorcientoDescuento extends Decorator {
    public DiesPorcientoDescuento(Component component) {
        super(component);
    }

    @Override
    public double getPrice() {
        return component.getPrice() * 0.9;
    }
}

