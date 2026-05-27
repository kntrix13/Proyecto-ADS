package persistencia;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Deserializador {

    public String leerTexto(String nombreArchivo) {
        String contenido = "";

        try {
            BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo));
            String linea;

            while ((linea = lector.readLine()) != null) {
                contenido = contenido + linea + "\n";
            }

            lector.close();

            System.out.println("Información leída correctamente desde el archivo: " + nombreArchivo);

        } catch (IOException e) {
            System.out.println("Error al leer la información.");
        }

        return contenido;
    }
}