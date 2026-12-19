package Complementarios;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WriteReadNames {

    private File file = null;
    public Scanner sc = null;
    private FileWriter fw = null;
    private int numberNames = 5;

    private void createFile() {
        file = new File("resultados\\complementarios\\alumnos.txt");
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            fw = new FileWriter(file, true);
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private void automaticMode() {
        String[] names = {"Uno", "Dos", "Tres", "Cuatro", "Cinco"};

        try {
            for (String name : names) {
                for (int j = 0; j < name.length(); j++) {
                    fw.write(name.charAt(j));
                }
                fw.write("\n");
            }
            fw.close();
        } catch (IOException e) {
            System.err.println(e.getMessage());
        }
    }

    private void manualMode() throws IOException {
        System.out.println();
        sc.nextLine();

        for (int i = 0; i < numberNames; i++) {
            System.out.print("Digite el nombre [" + (i + 1) + "]: ");
            String name = sc.nextLine();

            try {
                fw.write(name + "\n");
            } catch (IOException e) {
                System.err.println("Error al escribir el nombre " + name);
            }
        }
        fw.close();
    }


    private void selectMode() {
        System.out.println("(1) Modo automatico (por defecto)");
        System.out.println("(2) Modo manual");
        System.out.print("Elija el modo de escritura >> ");
        try {
            int mode = sc.nextInt();
            if (mode == 2) {
                manualMode();
            } else {
                automaticMode();
            }
        } catch (Exception e) {
            System.err.println("Se eligio automatico por ser el modo por defecto.");
            automaticMode();
        }

        System.out.println("\nLos nombres han sido escritos!");
    }

    public static void main(String[] args) {
        WriteReadNames wn = new WriteReadNames();
        wn.sc = new Scanner(System.in);
        wn.createFile();
        wn.selectMode();
    }

}
