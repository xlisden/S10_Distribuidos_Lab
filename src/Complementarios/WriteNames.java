package Complementarios;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WriteNames {

    private File file = null;
    public Scanner sc = null;
    private FileWriter fw = null;
    private int numberNames = 5;

    private void createFile() {
        file = new File("resultados\\complementarios\\alumnos.txt");
        try {
            file.createNewFile();
            fw = new FileWriter(file, true);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }

    }

    private void automaticMode() {
        String[] names = {"Uno", "Dos", "Tres", "Cuatro", "Cinco"};

        try {
            for (String name : names) {
                fw.write(name + "\n");
            }
            fw.close();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private void manualMode() {
        System.out.println();
        sc.nextLine();

        for (int i = 0; i < numberNames; i++) {
            System.out.print("Digite el nombre [" + (i + 1) + "]: ");
            String name = sc.nextLine();

            try {
                for (int j = 0; j < name.length(); j++) {
                    fw.write(name.charAt(j));
                }
                fw.write("\n");
                fw.close();
            } catch (IOException e) {
                System.err.println("Error al escribir el nombre " + name);
            }
        }
    }


    private void selectMode() {
        System.out.println("(1) Modo automatico (por defecto)");
        System.out.println("(2) Modo manual");
        System.out.print("Elija el modo de escritura >> ");
        try {
            int mode = sc.nextInt();
            if (mode == 2) {
                manualMode();
            }
        } catch (Exception e) {
            System.err.println("Se eligio automatico por ser el modo por defecto.");
        }
        automaticMode();
        System.out.println("\nLos nombres han sido escritos!");
    }

    public static void main(String[] args) {
        WriteNames wn = new WriteNames();
        wn.sc = new Scanner(System.in);
        wn.createFile();
        wn.selectMode();
    }

}
