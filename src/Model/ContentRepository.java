package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Interfaz para el repositorio de contenidos.
 */

import java.util.List;
import java.util.Optional;

public interface ContentRepository {
    void save(Content c);
    Optional<Content> findById(String id);
    List<Content> findAll();
    void delete(String id);
    List<Content> findByType(String type);
    List<Content> findByCategory(String categoryName);
}
