

package com.mycompany.tiendaonlinederopa2;

import com.mycompany.tiendaonlinederopa2.Decorator.AddProductCommand;
import com.mycompany.tiendaonlinederopa2.Decorator.Invoker;
import com.mycompany.tiendaonlinederopa2.Decorator.RemoveProductCommand;
import com.mycompany.tiendaonlinederopa2.DiscountManager.Component;
import com.mycompany.tiendaonlinederopa2.DiscountManager.DescuentoCategoria;
import com.mycompany.tiendaonlinederopa2.DiscountManager.DiesPorcientoDescuento;
import com.mycompany.tiendaonlinederopa2.DiscountManager.DiscountManager;
import com.mycompany.tiendaonlinederopa2.Product.Product;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class TiendaOnlineDeRopa2 {

    
    
public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DiscountManager manager = DiscountManager.getInstance();
        Invoker invoker = new Invoker();

        List<Component> productos = new ArrayList<>();
        Component productoSeleccionado = null;

        int opcion;

        do {
            System.out.println("O--=(__(0Y0)__)=--O");
            System.out.println(" ");
            System.out.println("O--=(__(MENÚ TIENDA DE ROPA)___)=--O");
            System.out.println(" ");
            System.out.println("1. Crear producto base");
            System.out.println("2. Aplicar 10% de descuento");
            System.out.println("3. Aplicar descuento por categoría (20%)");
            System.out.println("4. Ver precios con descuentos");
            System.out.println("5. Aplicar descuento final con DiscountManager");
            System.out.println("6. Agregar producto (Command)");
            System.out.println("7. Eliminar producto (Command)");
            System.out.println("8. Ejecutar comandos");
            System.out.println("9. Mostrar todos los productos agregados");
            System.out.println("0. Salir");
            System.out.println(" ");
            System.out.println("O--=(__)=--O");
            System.out.println(" ");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer
                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese nombre del producto: ");
                        String nombre = scanner.nextLine();
                        System.out.print("Ingrese precio del producto: ");
                        double precio = scanner.nextDouble();
                        scanner.nextLine(); // Limpiar buffer
                        Component nuevoProducto = new Product(nombre, precio);
                        productos.add(nuevoProducto);
                        productoSeleccionado = nuevoProducto;
                        System.out.println("Producto creado y seleccionado: " + nombre + " - $" + precio);
                        break;

                    case 2:
                        if (productoSeleccionado != null) {
                            productoSeleccionado = new DiesPorcientoDescuento(productoSeleccionado);
                            System.out.println("Descuento del 10% aplicado.");
                        } else {
                            System.out.println("Primero debe crear un producto.");
                        }
                        break;

                    case 3:
                        if (productoSeleccionado != null) {
                            productoSeleccionado = new DescuentoCategoria(productoSeleccionado);
                            System.out.println("Descuento por categoria aplicado.");
                        } else {
                            System.out.println("Primero debe crear un producto.");
                        }
                        break;

                    case 4:
                        if (productoSeleccionado != null) {
                            System.out.println("Producto seleccionado con descuentos: $" + productoSeleccionado.getPrice());
                        } else {
                            System.out.println("No hay producto seleccionado.");
                        }
                        break;

                    case 5:
                        if (productoSeleccionado != null) {
                            double precioFinal = manager.applyDiscount(productoSeleccionado);
                            System.out.println("Precio final aplicado por DiscountManager: $" + precioFinal);
                        } else {
                            System.out.println("Primero debe crear y aplicar descuentos al producto.");
                        }
                        break;

                    case 6:
                        if (productoSeleccionado != null) {
                            invoker.addCommand(new AddProductCommand(productoSeleccionado));
                            System.out.println("Comando para agregar producto añadido.");
                        } else {
                            System.out.println("Primero debe seleccionar un producto.");
                        }
                        break;

                    case 7:
                        if (productoSeleccionado != null) {
                            invoker.addCommand(new RemoveProductCommand(productoSeleccionado));
                            System.out.println("Comando para eliminar producto añadido.");
                        } else {
                            System.out.println("Primero debe seleccionar un producto.");
                        }
                        break;

                    case 8:
                        System.out.println("Ejecutando comandos:");
                        invoker.ejecutarComandos();
                        break;

                    case 9:
                        if (productos.isEmpty()) {
                            System.out.println("No hay productos agregados.");
                        } else {
                            System.out.println("Lista de productos agregados:");
                            for (int i = 0; i < productos.size(); i++) {
                                Component p = productos.get(i);
                                System.out.println((i + 1) + ". " + p.getDescription() + " - $" + p.getPrice());
                            }
                        }
                        break;

                    case 0:
                        System.out.println("Gracias por usar la tienda. ¡Hasta pronto!");
                        break;

                    default:
                        System.out.println("Opcion no valida.");
                }

            } catch (InputMismatchException e) {
                System.out.println("¡Error! Debes ingresar un número válido.");
                scanner.next(); // Limpiar entrada inválida
                opcion = -1;
            }

        } while (opcion != 0);

        scanner.close();
    }


}
