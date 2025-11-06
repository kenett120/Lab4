package Controller;

import Model.*;
import View.MainView;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Controlador que conecta la vista con los servicios del modelo.
 */

public class ContentController {

    private final MainView view;
    private final ContentService contentService;
    private final ReportService reportService;
    private final AuthController authController;
    private User currentUser;

    public ContentController(MainView view, ContentService contentService, ReportService reportService, AuthController authController) {
        this.view = view;
        this.contentService = contentService;
        this.reportService = reportService;
        this.authController = authController;
    }

    public void start() {
        view.mostrarMensaje("Bienvenido al CMS de EGA.");
        boolean running = true;
        while (running) {
            int option = view.mostrarMenuPrincipal();
            switch (option) {
                case 1 -> login();
                case 2 -> createContent();
                case 3 -> editContent();
                case 4 -> publishContent();
                case 5 -> deleteContent();
                case 6 -> searchMenu();
                case 7 -> showReports();
                case 8 -> listAll();
                case 9 -> {
                    view.mostrarMensaje("Saliendo...");
                    running = false;
                }
                default -> view.mostrarMensaje("Opción no válida.");
            }
        }
    }

    private void login() {
        String id = view.input("Usuario (admin/editor): ");
        String pass = view.input("Contraseña (admin/editor) (puede dejar vacío para pruebas): ");
        User u = authController.login(id, pass);
        if (u == null) {
            view.mostrarMensaje("Credenciales inválidas.");
        } else {
            currentUser = u;
            view.mostrarMensaje("Sesión iniciada como: " + u.getName() + " (" + u.getRole() + ")");
        }
    }

    private void createContent() {
        if (!ensureLoggedIn()) return;
        if (!currentUser.canEdit()) {
            view.mostrarMensaje("No tienes permiso para crear contenido.");
            return;
        }
        int tipo = view.mostrarMenuCrear();
        if (tipo == 0) return;
        String id = view.input("ID: ");
        String title = view.input("Título: ");
        String desc = view.input("Descripción corta: ");
        switch (tipo) {
            case 1 -> { // Article
                String body = view.input("Cuerpo del artículo: ");
                Article a = new Article(id, title, desc, currentUser.getName(), body);
                addCategoriesTags(a);
                contentService.create(a);
                view.mostrarMensaje("Artículo creado (estado DRAFT).");
            }
            case 2 -> { // Video
                String url = view.input("URL del video: ");
                int dur = Integer.parseInt(view.input("Duración en segundos: "));
                Video v = new Video(id, title, desc, currentUser.getName(), url, dur);
                addCategoriesTags(v);
                contentService.create(v);
                view.mostrarMensaje("Video creado (estado DRAFT).");
            }
            case 3 -> { // Image
                String url = view.input("URL de la imagen: ");
                String res = view.input("Resolución (ej. 1920x1080): ");
                ImageContent img = new ImageContent(id, title, desc, currentUser.getName(), url, res);
                addCategoriesTags(img);
                contentService.create(img);
                view.mostrarMensaje("Imagen creada (estado DRAFT).");
            }
            default -> view.mostrarMensaje("Tipo no válido.");
        }
    }

    private void addCategoriesTags(Content c) {
        String cats = view.input("Categorías (separadas por coma) o deje vacío: ");
        if (!cats.isBlank()) {
            String[] arr = cats.split(",");
            for (int i = 0; i < arr.length; i++) {
                String name = arr[i].trim();
                if (!name.isEmpty()) c.addCategory(new Category(c.getId() + "_cat" + i, name));
            }
        }
        String tags = view.input("Tags (separados por coma) o deje vacío: ");
        if (!tags.isBlank()) {
            for (String t : tags.split(",")) {
                String tt = t.trim();
                if (!tt.isEmpty()) c.addTag(new Tag(tt));
            }
        }
    }

    private void editContent() {
        if (!ensureLoggedIn()) return;
        if (!currentUser.canEdit()) {
            view.mostrarMensaje("No tienes permiso para editar contenido.");
            return;
        }
        String id = view.input("ID del contenido a editar: ");
        Optional<Content> oc = contentService.findById(id);
        if (oc.isEmpty()) { view.mostrarMensaje("No encontrado."); return; }
        Content c = oc.get();
        view.mostrarMensaje("Editando: " + c.getTitle() + " (" + c.getType() + ")");
        String newTitle = view.input("Nuevo título (enter para conservar): ");
        if (!newTitle.isBlank()) c.setTitle(newTitle);
        String newDesc = view.input("Nueva descripción (enter para conservar): ");
        if (!newDesc.isBlank()) c.setDescription(newDesc);
        if (c instanceof Article a) {
            String newBody = view.input("Nuevo cuerpo (enter para conservar): ");
            if (!newBody.isBlank()) a.setBody(newBody);
        }
        // persistir cambios
        contentService.create(c);
        view.mostrarMensaje("Contenido actualizado.");
    }

    private void publishContent() {
        if (!ensureLoggedIn()) return;
        String id = view.input("ID del contenido a publicar: ");
        try {
            contentService.publish(id, currentUser);
            view.mostrarMensaje("Contenido publicado correctamente.");
        } catch (IllegalAccessException e) {
            view.mostrarMensaje("No tienes permisos para publicar.");
        } catch (Exception e) {
            view.mostrarMensaje("Error: " + e.getMessage());
        }
    }

    private void deleteContent() {
        if (!ensureLoggedIn()) return;
        if (!currentUser.canDelete()) {
            view.mostrarMensaje("No tienes permiso para eliminar contenido.");
            return;
        }
        String id = view.input("ID del contenido a eliminar: ");
        contentService.delete(id);
        view.mostrarMensaje("El contenido (si existía) fue eliminado.");
    }

    private void searchMenu() {
        view.mostrarMensaje("\n-- Buscar / Filtrar --");
        view.mostrarMensaje("1. Buscar por tipo (Article/Video/Image)");
        view.mostrarMensaje("2. Buscar por categoría");
        view.mostrarMensaje("0. Volver");
        int opt = view.readInt();
        switch (opt) {
            case 1 -> {
                String type = view.input("Tipo: ");
                List<Content> res = contentService.findByType(type);
                printContents(res);
            }
            case 2 -> {
                String cat = view.input("Nombre de categoría: ");
                List<Content> res = contentService.findByCategory(cat);
                printContents(res);
            }
            default -> {}
        }
    }

    private void showReports() {
        view.mostrarMensaje(reportService.resumenPorTipo());
        view.mostrarMensaje(reportService.resumenPorCategoria());
    }

    private void listAll() {
        List<Content> all = contentService.listAll();
        printContents(all);
    }

    private void printContents(List<Content> list) {
        if (list.isEmpty()) { view.mostrarMensaje("No hay resultados."); return; }
        for (Content c : list) {
            StringBuilder sb = new StringBuilder();
            sb.append("ID: ").append(c.getId());
            sb.append(" | Título: ").append(c.getTitle());
            sb.append(" | Tipo: ").append(c.getType());
            sb.append(" | Estado: ").append(c.getStatus());
            sb.append(" | Autor: ").append(c.getAuthorId());
            sb.append("\n  Categorías: ");
            if (c.getCategories().isEmpty()) sb.append("ninguna");
            else c.getCategories().forEach(cat -> sb.append(cat.getName()).append(", "));
            sb.append("\n  Tags: ");
            if (c.getTags().isEmpty()) sb.append("ninguno");
            else c.getTags().forEach(t -> sb.append(t.getName()).append(", "));
            sb.append("\n  Preview: ");
            if (c instanceof Renderable r) sb.append(r.preview());
            view.mostrarMensaje(sb.toString());
        }
    }

    private boolean ensureLoggedIn() {
        if (currentUser == null) {
            view.mostrarMensaje("Primero debes iniciar sesión (opción 1).");
            return false;
        }
        return true;
    }
}

