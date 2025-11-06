package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Interfaz que obliga a implementar comportamiento de publicación.
 */

import java.time.LocalDateTime;

public interface Publishable {
    void publish(String publishedBy, LocalDateTime when);
}
