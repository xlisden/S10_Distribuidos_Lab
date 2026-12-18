package Semana1.lab1_Files;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;

public class FilesDirectoryOperations {

    public static Path crearPath(String cadena) {
        Path ruta = Paths.get(cadena);
        return ruta;
    }

    public static void existeCarpeta(File file) {
        if (file.exists()) {
            System.out.println("Carpeta/archivo existente: " + file.toString());
        } else {
            System.out.println("Carpeta/archivo no encontrada");
        }
        if (file.isDirectory()) {
            System.out.println("Es una carpeta");
        }
        if (file.isFile()) {
            System.out.println("Es un archivo");
        }
    }

    // no es el contenido del archivo => file representa a un path
    // lo que contiene la carpeta
    // no es recursivo
    public static void listarContenido(File file) {
        String[] listado = file.list();
        if (listado == null || listado.length == 0) {
            System.out.println("No hay elementos dentro");
        } else {
            for (int i = 0; i < listado.length; i++) {
                System.out.println(listado[i]);
            }
        }
    }

    public static void listarContenidoChooser() {
        JFileChooser selector = new JFileChooser();
        selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

        int rpta = selector.showOpenDialog(selector);

        if (rpta == JFileChooser.APPROVE_OPTION) {
            File file = selector.getSelectedFile();
//            String[] listado = file.list();
//            if (listado == null || listado.length == 0) {
//                System.out.println("No hay elementos dentro");
//            } else {
//                for (int i = 0; i < listado.length; i++) {
//                    System.out.println(listado[i]);
//                }
//            }
            listarContenido(file);
        }
    }

    public static void analizaFile(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                System.out.println("Nombre: " + file.getName());
                System.out.println("Su ruta es absoluta: " + file.isAbsolute());
                System.out.println("Ultima modificacion: " + file.lastModified());
                System.out.println("Tamaño: " + file.length());
                System.out.println("Tamaño: " + file.length());

                BasicFileAttributes attr = null;
                try {
                    attr = Files.readAttributes(file.toPath(), BasicFileAttributes.class);
                } catch (IOException ex) {
                    System.out.println("Error al obtener atributos del file");
                }

                System.out.println("creationTime: " + attr.creationTime());
                System.out.println("lastAccessTime: " + attr.lastAccessTime());
                System.out.println("lastModifiedTime: " + attr.lastModifiedTime());
            }

            if (file.isDirectory()) {
                String directorio[] = file.list();
                System.out.println("El contenido del directorio es: ");
                for (String valor : directorio) {
                    System.out.println("Elemento: " + valor);
                }
            }
        } else {
            System.out.println(file.getName() + " No existe ");
        }
    }

    public void ruta() {
        System.out.println(this.getClass().getResource("Texto.txt"));
    }

    public static void main(String[] args) {
//        Path path1 = Paths.get("c:\\Ejem\\fotos");
//        Path path2 = Paths.get("c:\\Ejem\\texto1.txt");
//        Path path3 = Paths.get("c:\\Ejem");
        Path path1 = Paths.get("D:\\universidad\\Dist\\fotos");
        Path path2 = Paths.get("D:\\universidad\\Dist\\texto1.txt");
        Path path3 = Paths.get("D:\\universidad\\Dist");

//        File file = new File("c:\\Ejem\\fotos");
//        File file = new File("D:\\universidad\\Dist\\Ej10");
        File file = new File(path1.toString());
        existeCarpeta(file);
        existeCarpeta(new File(path2.toString()));
        listarContenido(new File(path3.toString()));
//        listarContenidoChooser();
        System.out.println("----------actual---------");
        Path rutaActual = crearPath("Semana1.lab1_Files/Texto.txt");
        //Path rutaActual2 = crearPath();

        File fileA = new File(rutaActual.toString());
        existeCarpeta(fileA);
        FilesDirectoryOperations f = new FilesDirectoryOperations();
        f.ruta();

//        File file3 = new File("C:\\Ejem\\Texto1.txt");
        File file3 = new File("D:\\universidad\\Dist\\Texto1.txt");
        analizaFile(file3);
    }
}
