package persistencia;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Serializador {

    public void guardarTexto(String nombreArchivo, String contenido) {
        try {
            Files.writeString(Path.of(nombreArchivo), contenido, StandardCharsets.UTF_8);

            System.out.println("Información guardada correctamente en el archivo: " + nombreArchivo);

        } catch (IOException e) {
            System.out.println("Error al guardar la información.");
        }
    }
}
