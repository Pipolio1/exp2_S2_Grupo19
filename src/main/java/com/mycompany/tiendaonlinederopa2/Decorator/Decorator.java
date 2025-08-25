
package com.mycompany.tiendaonlinederopa2.Decorator;

import com.mycompany.tiendaonlinederopa2.DiscountManager.Component;


// Clase abstracta que actúa como base para los decoradores
public abstract class Decorator implements Component {
    protected Component component; // Referencia al componente decorado

    public Decorator(Component component) {
        this.component = component;
    }

    @Override
    public double getPrice() {
        return component.getPrice();
    }

    @Override
    public String getDescription() {
        return component.getDescription();
    }
}

