package Model;

/*
 * Autor: Kenett Ortega
 * Carné: 25777
 * Descripción: Servicio que genera reportes simples sobre los contenidos.
 */

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {

    private final ContentRepository repo;

    public ReportService(ContentRepository repo) {
        this.repo = repo;
    }

    public String resumenPorTipo() {
        List<Content> all = repo.findAll();
        Map<String, Long> counts = all.stream().collect(Collectors.groupingBy(Content::getType, Collectors.counting()));
        StringBuilder sb = new StringBuilder();
        sb.append("Resumen por tipo:\n");
        counts.forEach((k,v) -> sb.append(String.format("- %s: %d\n", k, v)));
        return sb.toString();
    }

    public String resumenPorCategoria() {
        List<Content> all = repo.findAll();
        Map<String, Long> counts = all.stream()
                .flatMap(c -> c.getCategories().stream())
                .collect(Collectors.groupingBy(Category::getName, Collectors.counting()));
        StringBuilder sb = new StringBuilder();
        sb.append("Resumen por categoría:\n");
        if (counts.isEmpty()) sb.append("- Ninguna categoría definida\n");
        counts.forEach((k,v) -> sb.append(String.format("- %s: %d\n", k, v)));
        return sb.toString();
    }
}

