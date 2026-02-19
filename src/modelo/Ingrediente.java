package modelo;

public class Ingrediente {
    String nombre;
    boolean lavado;
    boolean cocinado;

    public Ingrediente(String nombre){
        this.nombre = nombre;
        this.lavado = false;
        this.cocinado = false;
    }
    public void lavar(){
        lavado = true;
        System.out.println(nombre+ " fue lavado");
    }
    public void cocinar(){
        if (lavado) {
            cocinado = true;
            System.out.println(nombre + " fue cocinado");
        }else{
            System.out.println("No puedes cocinar "+nombre+ " sin lavarlo");
        }
    }
    public void estado(){
        System.out.println("Ingredientes: "+ nombre+ "|lavado: "+lavado +"|cocinado: "+cocinado);
    }


    }

