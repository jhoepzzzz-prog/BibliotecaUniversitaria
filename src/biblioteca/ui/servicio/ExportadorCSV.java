package biblioteca.ui.servicio;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ExportadorCSV {

    public static void exportar(
            Path archivo,
            List<PrestamoDTO> prestamos
    ) throws IOException {

        try (BufferedWriter writer = Files.newBufferedWriter(
                archivo, StandardCharsets.UTF_8)) {

            writer.write('\uFEFF');
            writer.write("ID;Libro;Fecha prestamo;Fecha devolucion;Estado");
            writer.newLine();

            for (PrestamoDTO p : prestamos) {
                writer.write(
                    p.id() + ";" +
                    escapar(p.tituloLibro()) + ";" +
                    escapar(p.fechaPrestamo()) + ";" +
                    escapar(p.fechaDevolucion()) + ";" +
                    escapar(p.estado())
                );

                writer.newLine();
            }
        }
    }

    private static String escapar(Object valor) {
        String texto = valor == null ? "" : valor.toString();

        if (texto.matches("(?s)^[\\s]*[=+\\-@].*")) {
            texto = "'" + texto;
        }

        return "\"" + texto.replace("\"", "\"\"") + "\"";
    }
}
