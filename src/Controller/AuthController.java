package Controller;

import Model.User;
import Model.UserRole;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Controlador responsable de autenticación simple (demo).
 *              En un sistema real usaría hashing y almacenamiento seguro.
 */

public class AuthController {

    // Demo: usuarios predefinidos
    public User login(String id, String password) {
        // En la entrega se usan credenciales demo:
        // admin / admin  -> rol ADMIN
        // editor / editor -> rol EDITOR
        if ("admin".equals(id) && "admin".equals(password)) {
            return new User("admin", "Admin", UserRole.ADMIN);
        } else if ("editor".equals(id) && "editor".equals(password)) {
            return new User("editor", "Editor", UserRole.EDITOR);
        }
        // también permitir login con id/name para pruebas rápidas
        if ("Admin".equalsIgnoreCase(id) && password.isEmpty()) {
            return new User("admin", "Admin", UserRole.ADMIN);
        }
        if ("Editor".equalsIgnoreCase(id) && password.isEmpty()) {
            return new User("editor", "Editor", UserRole.EDITOR);
        }
        return null;
    }
}
