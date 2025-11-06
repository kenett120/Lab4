package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Representa un video con URL y duración. Implementa
 *              Publishable y Renderable.
 */

import java.time.LocalDateTime;

public class Video extends Content implements Publishable, Renderable {

    private String videoUrl;
    private int durationSeconds;
    private String publishedBy;
    private LocalDateTime publishedAt;

    public Video(String id, String title, String description, String authorId, String videoUrl, int durationSeconds) {
        super(id, title, description, authorId);
        this.videoUrl = videoUrl;
        this.durationSeconds = durationSeconds;
    }

    public String getVideoUrl() { return videoUrl; }
    public int getDurationSeconds() { return durationSeconds; }

    @Override
    public void publish(String publishedBy, LocalDateTime when) {
        this.status = ContentStatus.PUBLISHED;
        this.publishedBy = publishedBy;
        this.publishedAt = when;
    }

    @Override
    public String render() {
        return "Video: " + title + "\nPor: " + authorId + "\nURL: " + videoUrl + "\nDuración: " + durationSeconds + "s";
    }

    @Override
    public String preview() {
        return "Video: " + title + " (" + durationSeconds + "s) - " + description;
    }

    @Override
    public String getType() { return "Video"; }
}

