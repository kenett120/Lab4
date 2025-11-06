package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Representa un artículo con cuerpo textual. Implementa
 *              Publishable y Renderable para publicar y mostrar.
 */

import java.time.LocalDateTime;

public class Article extends Content implements Publishable, Renderable {

    private String body;
    private String publishedBy;
    private LocalDateTime publishedAt;

    public Article(String id, String title, String description, String authorId, String body) {
        super(id, title, description, authorId);
        this.body = body;
    }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; this.updatedAt = LocalDateTime.now(); }

    @Override
    public void publish(String publishedBy, LocalDateTime when) {
        this.status = ContentStatus.PUBLISHED;
        this.publishedBy = publishedBy;
        this.publishedAt = when;
    }

    @Override
    public String render() {
        return "Artículo: " + title + "\nPor: " + authorId + "\n\n" + body;
    }

    @Override
    public String preview() {
        int len = Math.min(100, body.length());
        return body.substring(0, len) + (body.length() > len ? "..." : "");
    }

    @Override
    public String getType() { return "Article"; }
}

