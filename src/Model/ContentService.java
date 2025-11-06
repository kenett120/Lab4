package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Servicio que contiene la lógica de negocio sobre contenidos.
 */

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class ContentService {

    private final ContentRepository repo;

    public ContentService(ContentRepository repo) {
        this.repo = repo;
    }

    public void create(Content c) {
        repo.save(c);
    }

    public Optional<Content> findById(String id) {
        return repo.findById(id);
    }

    public List<Content> listAll() {
        return repo.findAll();
    }

    public void delete(String id) {
        repo.delete(id);
    }

    public void publish(String id, User user) throws IllegalAccessException {
        Optional<Content> oc = repo.findById(id);
        if (oc.isEmpty()) throw new IllegalArgumentException("Contenido no encontrado");
        Content c = oc.get();
        if (!user.canPublish()) throw new IllegalAccessException("Usuario no tiene permiso para publicar");
        if (c instanceof Publishable p) {
            p.publish(user.getName(), LocalDateTime.now());
            repo.save(c);
        } else {
            throw new IllegalArgumentException("Contenido no es publicable");
        }
    }

    public List<Content> findByType(String type) {
        return repo.findByType(type);
    }

    public List<Content> findByCategory(String categoryName) {
        return repo.findByCategory(categoryName);
    }
}

