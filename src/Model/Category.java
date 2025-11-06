package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Clase simple para representar categorías.
 */

public class Category {
    private final String id;
    private final String name;

    public Category(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() { return name; }
}

