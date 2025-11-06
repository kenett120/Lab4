package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Clase simple para representar etiquetas (tag).
 */

public class Tag {
    private final String name;
    public Tag(String name) { this.name = name; }
    public String getName() { return name; }
    @Override
    public String toString() { return name; }
}

