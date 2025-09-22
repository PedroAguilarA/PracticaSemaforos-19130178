/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.crucevial;

import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author danpe
 */
public class Semaforo implements Runnable{
    
    
    private String nombre;
    private boolean activo;
    private Semaforo otro;

    public Semaforo(String nombre, boolean activo) {
        this.nombre = nombre;
        this.activo = activo;
    }
    public void setOtro(Semaforo otro){
        this.otro=otro;
        
    }
    
    public void activar(){
        this.activo=true;
    }
    
    public void desactivar(){
        this.activo=false;     
    }

    @Override
    public void run(){
        
        while(true){
            if(activo){
                try {
                    System.out.println(nombre + " ROJO");
                    Thread.sleep(1000);
                    
                    System.out.println(nombre + " AMARILLO");
                    Thread.sleep(1000);
                    
                    System.out.println(nombre + " VERDE");
                    Thread.sleep(1000);
                    
                    
                    this.desactivar();
                    otro.activar();
                    
                } catch (InterruptedException ex) {
                    Logger.getLogger(Semaforo.class.getName()).log(Level.SEVERE, null, ex);
                    System.out.println("AQUI FALLL ALGO");
               }
            }else {
                try {
                    Thread.sleep(200);
                    continue;
                } catch (InterruptedException ex) {
                    Logger.getLogger(Semaforo.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        
   
    }
    
    
}
