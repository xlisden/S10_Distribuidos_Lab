
package Semana2.lab3_BufferedStream;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.JFileChooser;


public class FileBufferedStream {
    
    BufferedReader bfr = null;
    BufferedWriter bfw = null;
    
    public File selectFile(int tipo) {
        File file = null;
        JFileChooser selector = new JFileChooser();
        switch (tipo) {
            case 1:
                selector.setFileSelectionMode(JFileChooser.FILES_ONLY); // tambien enlista carpetas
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
    
    public void leerDatos() throws FileNotFoundException, IOException{
    
        String lineaCadena;
        File file = selectFile(2);
        bfr = new BufferedReader(new FileReader(file));
        
        while(true){
            lineaCadena = bfr.readLine();
            if(lineaCadena == null){
                System.out.println("");
                bfr.close();
                break;
            }else{
                System.out.println(lineaCadena);
            }
        }                  
    }
    
    public void escribirDatos(String cadena) throws IOException{          
        File file = selectFile(1);
        
        bfw = new BufferedWriter(new FileWriter(file, true));
        
        bfw.write(cadena);
        bfw.close();
    }
    
    public static void main(String[] args) throws IOException {
        FileBufferedStream ob1= new FileBufferedStream();
        ob1.escribirDatos("\n pedro e carlos");
        ob1.leerDatos();
    }
    
}
