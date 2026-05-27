package persistencia;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Deserializador {

    public String leerTexto(String nombreArchivo) {
        String contenido = "";

        try {
            contenido = Files.readString(Path.of(nombreArchivo), StandardCharsets.UTF_8);

            System.out.println("Información leída correctamente desde el archivo: " + nombreArchivo);

        } catch (IOException e) {
            System.out.println("Error al leer la información.");
        }

        return contenido;
    }
}
