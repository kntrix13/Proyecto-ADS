package persistencia;

import java.io.FileWriter;
import java.io.IOException;

public class Serializador {

    public void guardarTexto(String nombreArchivo, String contenido) {
        try {
            FileWriter escritor = new FileWriter(nombreArchivo);
            escritor.write(contenido);
            escritor.close();

            System.out.println("Información guardada correctamente en el archivo: " + nombreArchivo);

        } catch (IOException e) {
            System.out.println("Error al guardar la información.");
        }
    }
}