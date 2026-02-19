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

        this.pntsSatisfaccion = pntsSatisfaccion;
        this.nombre = nombre;
this. paciencia = paciencia;
        this.seHaIdo = false;
    }
    int PntsSatisfaccion = paciencia;
    public String Pedidorecibido() {


        if (seHaIdo == true) {
            return "¡Oh no! Arturo llegó tarde, el cliente ya no está.";
        }


        if (this.cronometro != null) {
            this.cronometro.cancel();
        }
        if (PntsSatisfaccion>= 80) {
            estrellas = 5;

        }
        else{
            if  (PntsSatisfaccion >= 60){
                estrellas = 4;

            }

            else{

                if(PntsSatisfaccion >=40)   {
                    estrellas = 3;
                } else{

                    if(PntsSatisfaccion >=30)   {
                        estrellas = 2;
                    }else{

                        if(PntsSatisfaccion >=20)   {
                            estrellas = 1;
                        } else{

                            if(PntsSatisfaccion>=10)   {
                                estrellas = 0;
                            }

                        }

                    }

                }

            }

        }

        return nombre + "Te da " + estrellas + "puntos de estrellas";
    }
    public void esperarComida() {
      this. paciencia = 100;

 Timer cronometro = new Timer();

        TimerTask menosPaciencia = new TimerTask() {

            @Override
            public void run() {

                System.out.println(nombre + " está esperando... Paciencia actual: " + paciencia);

                // verificamos si se acabó
                if (paciencia <= 0) {
                    enojarse();
                    cronometro.cancel(); // detenemos el reloj

       }       paciencia -= 10; }

            };

        cronometro.schedule(menosPaciencia, 0, 1000);


    }



    public void enojarse () {
        seHaIdo = true;
        System.out.println(nombre + " se hartó de esperar a Arturo y se fue sin pagar.");


    }



}

