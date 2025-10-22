package examen;

import java.io.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Archivo {
    
    public void ArregloAAcrhivo(Entidad [] arr, int i, String nomArchivo){       
        FileWriter fw;
        PrintWriter pluma;
        
        try {
            fw = new FileWriter(nomArchivo);
            pluma = new PrintWriter(fw);
            
            for(int c=0; c<i;c++){
                if(arr[c].getExistencias()==0){
            pluma.println(arr[c].getId() + "/" + arr[c].getNombre() + "/" + arr[c].getExistencias() + "/" + arr[c].getPrecio() + "/" + arr[c].getUnidad() + "/" + arr[c].getDescripcion());
            }      
            }
            pluma.flush();
            pluma.close();
            fw.close();
            
        } catch (IOException ex) {
            System.out.println("Error: " + ex.getMessage());           
        } 
    }
    /*public void Existencias(Entidad arr[],int i,String nomArchivo){
    FileWriter fw;
    PrintWriter pluma;
    
    try{
        fw=new FileWriter(nomArchivo);
        pluma=new PrintWriter(fw);
        
        for (int c = 0; c < i; c++) {
           if(arr[c].getExistencias()==0){
               pluma.println(arr[c].toString());
            }            
        }
        fw.close();        
    }catch(IOException e){
        e.printStackTrace();
        System.out.println("No se encuentra tal archivo");
    }
    
    return true;
    } */
public void ArchivoAArreglo(String nomArchivo,Entidad [] ref,int i) {
        
        File archivo = null;
        FileReader fr = null;
        BufferedReader br = null;
        
         // Apertura del fichero y creacion de BufferedReader para poder
         // hacer una lectura comoda (disponer del metodo readLine()).
            
        try {
            archivo = new File (nomArchivo);
            fr = new FileReader (archivo);
            br = new BufferedReader(fr);
            
            String linea;
            
            while((linea=br.readLine())!=null){
                Entidad temp = new Entidad();
                String [] apunta = linea.split("/");
                temp.setId(apunta[0]);
                temp.setNombre(apunta[1]);            
                temp.setExistencias(Integer.parseInt(apunta[2]));
                Trabajo t = new Trabajo();
                i=t.AgregarProducto(i, ref, temp);
                
            }
      
        } catch (FileNotFoundException ex) {
           System.out.println("Error: " + ex.getMessage());
        } catch (IOException ex) {
            Logger.getLogger(Archivo.class.getName()).log(Level.SEVERE, null, ex);
        }

}
}
