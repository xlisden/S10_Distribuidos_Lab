
package Semana1.lab1_Files;

import java.nio.file.Path;
import java.nio.file.Paths;

public class PathOperations {
    
    public static Path crearPath(String cadena){
        Path ruta = Paths.get(cadena);
        return ruta;
    }

    public static void extraerInformacionPath(Path ruta){
        System.out.println("Cadena: \t"+ruta.toString());
        System.out.println("Archivo: \t"+ruta.getFileName());
        System.out.println("Nombre(0): \t"+ruta.getName(0));
        System.out.println("Nro Nombres: \t"+ruta.getNameCount()); // cuantas sub carpetas
        System.out.println("Subruta (0,2): \t"+ruta.subpath(0, 2)); // ruta del name[0] al name[2]
        System.out.println("Ruta Padre: \t"+ruta.getParent());
        System.out.println("Raiz Ruta: \t"+ruta.getRoot()); // si es relativo, no tiene raiz
        System.out.println("===================================");
    }   
    
    public static void obtenerAbsolutePath(String cadena){
        Path path = Paths.get(cadena);
        Path absPath = path.toAbsolutePath(); // desde la raiz, desde c/d
        System.out.println("Absolute Path is: "+absPath);
        System.out.println("==================================");
    }
    public static void main(String[] args) {
        //Path rutaActual = crearPath("C:\\Ejem\\poder\\texto1.txt");
        Path rutaActual = crearPath("Semana1.lab1_Files/texto.txt");
        extraerInformacionPath(rutaActual);  
        obtenerAbsolutePath("\\tmp\\fotos"); // no verifica si existe
        obtenerAbsolutePath(rutaActual.toString());
    }    
}
