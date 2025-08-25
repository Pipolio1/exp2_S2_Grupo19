
package com.mycompany.tiendaonlinederopa2.Decorator;

import java.util.ArrayList;
import java.util.List;


// Clase que invoca los comandos
public class Invoker {
    private List<Command> commands = new ArrayList<>(); // Lista de comandos

    public void addCommand(Command command) {
        commands.add(command);
    }

    public void ejecutarComandos() {
        for (Command command : commands) {
            command.ejecutar();
        }
    }
}