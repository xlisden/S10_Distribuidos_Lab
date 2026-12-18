/*
FileOutputStream: escribir en el archivo
FileInputStream: leer del archivo

MUEVE UNA IMAGEN DE UN LUGAR A OTRO
 */
package Semana2.Lab1_ByteStream;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;

public class FileBytesStream2_MovImg {

    static FileInputStream fis = null;
    static FileOutputStream fos = null;
    static long[] bytesFile = null;

    public static File selectFile(int tipo) {
        File file = null;
        JFileChooser selector = new JFileChooser();
        switch (tipo) {
            case 1:
                selector.setFileSelectionMode(JFileChooser.FILES_ONLY);
                break;
            case 2:
                selector.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
                break;
        }
        int rpta = selector.showOpenDialog(selector);

        if (rpta == JFileChooser.APPROVE_OPTION) {
            file = selector.getSelectedFile();
            System.out.println("" + file.getPath());
        }
        return file;
    }

    public static void countBytes() {

        int numBytes = 0;
        int inByte = 0;
        File file = selectFile(1);
        try {
            fis = new FileInputStream(file);

            while (true) {
                inByte = fis.read();
                if (inByte != -1) {
                    numBytes++;
                    System.out.print(".");
                } else {
                    break;
                }
            }

        } catch (FileNotFoundException ex) {
            System.out.println("Error al abrir archivo");;
        } catch (IOException ex) {
            Logger.getLogger(FileBytesStream2_MovImg.class.getName()).log(Level.SEVERE, null, ex);
        }

        System.out.println("File: " + file.getPath());
        System.out.println("Bytes: " + numBytes + " Kb");
    }

    public static void moverFile() {

        File sourceFile = selectFile(1);
        File targetFile = new File(selectFile(2) + "\\" + sourceFile.getName());
//        ruta = selectFile(2)

        System.out.println("Origen: " + sourceFile);
        System.out.println("Destino: " + targetFile);

        // LEER BYTES 
        getBytes(sourceFile);
        // MOVER BYTES
        setBytes(targetFile);

    }

    public static void getBytes(File file) {

        Path filePath = file.toPath();
        BasicFileAttributes attr = null;
        try {
            attr = Files.readAttributes(filePath, BasicFileAttributes.class);
        } catch (IOException ex) {
            System.out.println("Error al acceder a atributos");
        }

        int inByte = 0, idxByte = 0;
        long cantBytes = attr.size();//Tamaño en bytes

        bytesFile = new long[(int) cantBytes];

        try {
            fis = new FileInputStream(file);
        } catch (FileNotFoundException ex) {
            System.out.println("Error al abrir archivo:");
        }

        while (true) {

            try {
                inByte = fis.read();
            } catch (IOException ex) {
                System.out.println("Error al leer baytes");
            }

            if (inByte == -1) {
                break;
            } else {
                bytesFile[idxByte] = inByte;
                idxByte++;
            }
        }
    }

    public static void setBytes(File file) {

        try {
            fos = new FileOutputStream(file);
        } catch (FileNotFoundException ex) {
            System.out.println("Error al abrir destino");
        }
        for (int i = 0; i < bytesFile.length; i++) {
            try {
                fos.write((int) bytesFile[i]);
            } catch (IOException ex) {
                System.out.println("Error el Escribir byte");
            }
        }
        System.out.println("Archivo movido");
    }

    public static void main(String[] args) {
        //countBytes();
        moverFile();
    }
}
