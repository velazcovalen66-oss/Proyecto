package modelo ;

import java.util.Timer;
import java.util.TimerTask;

public class Cliente {
    Timer cronometro;
    int pntsSatisfaccion;
    String nombre;
    int paciencia;
    boolean seHaIdo;
    int estrellas = 0;
    
    public Cliente(String nombre, int paciencia, boolean seHaIdo) {
        //No hacen falta los puntos de satisfaccion, podemos hacer las condiciones directamente con la paciencia
        this.nombre = nombre;
        this.paciencia = paciencia;
        this.seHaIdo = false;
    }
    
    public String pedidoRecibido() {
        if (seHaIdo) {
            return "¡Oh no! Arturo llegó tarde, " + nombre + " ya no está.";
        }

        if (this.cronometro != null) {
            this.cronometro.cancel();
            this.cronometro = null;
        }

        //Usamos directamente paciencia para hacer nuestras condiciones 
        if (paciencia >= 80) estrellas = 5;
        else if (paciencia >= 60) estrellas = 4;
        else if (paciencia >= 40) estrellas = 3;
        else if (paciencia >= 30) estrellas = 2;
        else if (paciencia >= 20) estrellas = 1;
        else estrellas = 0;

        return nombre + "Te da " + estrellas + " estrellas";
    }
    
    public void esperarComida() {
        // Aqui es donde estaba el error, antes volvias a declarar crono9metro como una varaible debido a que le asignabas el tipo "Timer"
        this.cronometro = new Timer();

        TimerTask menosPaciencia = new TimerTask() {
            @Override
            public void run() {

                System.out.println(nombre + " está esperando... Paciencia actual: " + paciencia);

                // verificamos si se acabó
                if (paciencia <= 0) {
                    enojarse();
                    cronometro.cancel(); // detenemos el reloj
                    cancel() // Para cancelar la ejecucion de menos paciencia 
                }
                paciencia -= 10; 
            }
        };

        cronometro.schedule(menosPaciencia, 0, 1000);
    }

    public void enojarse() {
        seHaIdo = true;seHaIdo = true;
        
        if (this.cronometro != null) {
            this.cronometro.cancel();
        }
        
        System.out.println(nombre + " se hartó de esperar a Arturo y se fue sin pagar.");
    }
}
