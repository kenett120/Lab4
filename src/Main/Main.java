package Main;

import Controller.AuthController;
import Controller.ContentController;
import Model.*;
import View.MainView;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Punto de entrada. Inicializa repositorios, servicios y la vista.
 */

public class Main {
    public static void main(String[] args) {
        // Inicializaciones
        InMemoryContentRepository repo = new InMemoryContentRepository();
        ContentService contentService = new ContentService(repo);
        ReportService reportService = new ReportService(repo);
        MainView view = new MainView();
        AuthController authController = new AuthController();

        // Datos demo (opcional)
        Article sample = new Article("A1", "Bienvenida a EGA", "Descripción breve", "Admin", "Contenido de ejemplo para el artículo.");
        sample.addCategory(new Category("c1","Educación"));
        sample.addTag(new Tag("introducción"));
        contentService.create(sample);

        Video sampleV = new Video("V1", "Tutorial", "Video de ejemplo", "Admin", "https://youtu.be/example", 120);
        sampleV.addCategory(new Category("c2","Tutoriales"));
        sampleV.addTag(new Tag("video"));
        contentService.create(sampleV);

        // Controlador principal
        ContentController controller = new ContentController(view, contentService, reportService, authController);
        controller.start();
    }
}
