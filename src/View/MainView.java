package View;

import java.util.Scanner;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Vista principal. Maneja la interacción por consola.
 */

public class MainView {

    private final Scanner scanner = new Scanner(System.in);

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public int mostrarMenuPrincipal() {
        System.out.println("\n--- CMS - EGA ---");
        System.out.println("1. Iniciar sesión");
        System.out.println("2. Crear contenido");
        System.out.println("3. Editar contenido");
        System.out.println("4. Publicar contenido (solo admin)");
        System.out.println("5. Eliminar contenido (solo admin)");
        System.out.println("6. Buscar / Filtrar");
        System.out.println("7. Reportes");
        System.out.println("8. Listar todos");
        System.out.println("9. Salir");
        System.out.print("Seleccione una opción: ");
        return readInt();
    }

    public int mostrarMenuCrear() {
        System.out.println("\n-- Crear contenido --");
        System.out.println("1. Artículo");
        System.out.println("2. Video");
        System.out.println("3. Imagen");
        System.out.println("0. Volver");
        System.out.print("Tipo: ");
        return readInt();
    }

    public String input(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public int readInt() {
        while (true) {
            try {
                String s = scanner.nextLine().trim();
                return Integer.parseInt(s);
            } catch (Exception e) {
                System.out.print("Entrada no válida. Intente de nuevo: ");
            }
        }
    }
}

