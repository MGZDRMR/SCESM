
package com.scesm.respaldo;


import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;


public class restauracion{
    
    private static restauracion instancia;
    
    //Creamos el método para generar la restauracion
    public void crearRestauracion(String ruta,String nombre) throws IOException{ 
        Process proceso = Runtime.getRuntime().exec("C:\\xampp\\mysql\\bin\\mysql --no-defaults -u root " + nombre); //aqui tienes que poner el nombre de la base de datos en la cual vas a restaurar el respaldo
        OutputStream salida = proceso.getOutputStream();
        FileInputStream archivo = new FileInputStream(ruta);
        
        byte[] buffer = new byte[1000];
        int byteLeido = archivo.read(buffer);
        
        while(byteLeido > 0){
            salida.write(buffer,0, byteLeido);
            byteLeido = archivo.read(buffer);
        }
        
        salida.flush();
        salida.close();
        archivo.close();
    }
    
    
    public static restauracion getInstance(){
        if(instancia == null){
            instancia = new restauracion();
        }
        return instancia;
    }
}