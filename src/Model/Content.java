package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Clase abstracta que contiene los atributos comunes a todos
 *              los tipos de contenido del CMS.
 */

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Content {
    protected String id;
    protected String title;
    protected String description;
    protected String authorId;
    protected LocalDateTime createdAt;
    protected LocalDateTime updatedAt;
    protected ContentStatus status;
    protected final List<Category> categories = new ArrayList<>();
    protected final List<Tag> tags = new ArrayList<>();

    public Content(String id, String title, String description, String authorId) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.authorId = authorId;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        this.status = ContentStatus.DRAFT;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getAuthorId() { return authorId; }
    public ContentStatus getStatus() { return status; }
    public List<Category> getCategories() { return categories; }
    public List<Tag> getTags() { return tags; }

    public void setTitle(String title) { this.title = title; this.updatedAt = LocalDateTime.now(); }
    public void setDescription(String description) { this.description = description; this.updatedAt = LocalDateTime.now(); }
    public void addCategory(Category c) { if (c != null) categories.add(c); }
    public void addTag(Tag t) { if (t != null) tags.add(t); }

    public abstract String getType();
}

