
package com.mycompany.tiendaonlinederopa2.DiscountManager;



public class DiscountManager {
    private static DiscountManager instance; // Instancia única
    
    // Constructor privado para evitar múltiples instancias
    private DiscountManager() {}

    // Método para obtener la instancia única
    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance;
    }

    // Método para aplicar descuento a un producto
    public double applyDiscount(Component product) {
        return product.getPrice();
    }
}

