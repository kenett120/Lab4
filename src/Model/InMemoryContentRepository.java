package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Implementación en memoria del repositorio de contenidos.
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class InMemoryContentRepository implements ContentRepository {

    private final List<Content> store = new ArrayList<>();

    @Override
    public synchronized void save(Content c) {
        findById(c.getId()).ifPresentOrElse(existing -> {
            store.remove(existing);
            store.add(c);
        }, () -> store.add(c));
    }

    @Override
    public synchronized Optional<Content> findById(String id) {
        return store.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    @Override
    public synchronized List<Content> findAll() {
        return new ArrayList<>(store);
    }

    @Override
    public synchronized void delete(String id) {
        findById(id).ifPresent(store::remove);
    }

    @Override
    public synchronized List<Content> findByType(String type) {
        return store.stream().filter(c -> c.getType().equalsIgnoreCase(type)).collect(Collectors.toList());
    }

    @Override
    public synchronized List<Content> findByCategory(String categoryName) {
        return store.stream().filter(c -> c.getCategories().stream().anyMatch(cat -> cat.getName().equalsIgnoreCase(categoryName))).collect(Collectors.toList());
    }
}

