package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Clase base para usuarios del CMS con comprobaciones de permisos.
 */

public class User {
    protected String id;
    protected String name;
    protected UserRole role;

    public User(String id, String name, UserRole role) {
        this.id = id;
        this.name = name;
        this.role = role;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public UserRole getRole() { return role; }

    public boolean canPublish() { return role == UserRole.ADMIN; }
    public boolean canDelete() { return role == UserRole.ADMIN; }
    public boolean canEdit() { return role == UserRole.ADMIN || role == UserRole.EDITOR; }
}
