
package com.scesm.respaldo;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;


public class respaldo{
    
    private static respaldo instancia;
    
    //Creamos el método para generar la copia
    public void crearBackup(String ruta) throws IOException{ //puede llamarse crearRespaldo()
        Process proceso = Runtime.getRuntime().exec("mysqldump --no-defaults -u root scesm"); //aqui pones tu ruta de Mysql , usuario y password
        InputStream entrada = proceso.getInputStream();
        FileOutputStream archivo = new FileOutputStream(ruta);
        
        byte[] buffer = new byte[1000];
        int byteLeido = entrada.read(buffer);
        
        while(byteLeido > 0){
            archivo.write(buffer,0, byteLeido);
            byteLeido = entrada.read(buffer);
        }
        
        archivo.close();
    }
    
    
    public static respaldo getInstance(){
        if(instancia == null){
            instancia = new respaldo();
        }
        return instancia;
    }
}
