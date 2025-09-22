


package com.mycompany.crucevial;

/**
 *
 * @author danpe
 */
public class CruceVial {

    public static void main(String[] args) {
        System.out.println("SEMAFOROS");
        
        Semaforo sem1 = new Semaforo("semaforo1", true);
        Semaforo sem2 = new Semaforo("semaforo2", false);

        // Conectar antes de iniciar
        sem1.setOtro(sem2);
        sem2.setOtro(sem1);

        Thread hilo1 = new Thread(sem1);
        Thread hilo2 = new Thread(sem2);

        // Ahora sí iniciar
        hilo1.start();
        hilo2.start();

      
    }
}
