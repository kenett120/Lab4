package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Representa una imagen (contenido gráfico). Implementa
 *              Publishable y Renderable.
 */

import java.time.LocalDateTime;

public class ImageContent extends Content implements Publishable, Renderable {

    private String imageUrl;
    private String resolution;
    private String publishedBy;
    private LocalDateTime publishedAt;

    public ImageContent(String id, String title, String description, String authorId, String imageUrl, String resolution) {
        super(id, title, description, authorId);
        this.imageUrl = imageUrl;
        this.resolution = resolution;
    }

    public String getImageUrl() { return imageUrl; }
    public String getResolution() { return resolution; }

    @Override
    public void publish(String publishedBy, LocalDateTime when) {
        this.status = ContentStatus.PUBLISHED;
        this.publishedBy = publishedBy;
        this.publishedAt = when;
    }

    @Override
    public String render() {
        return "Imagen: " + title + "\nPor: " + authorId + "\nURL: " + imageUrl + "\nResolución: " + resolution;
    }

    @Override
    public String preview() {
        return "Imagen: " + title + " [" + resolution + "]";
    }

    @Override
    public String getType() { return "Image"; }
}

