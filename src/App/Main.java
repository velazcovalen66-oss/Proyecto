package App;

import modelo.*;

public class Main {
    public static void main (String[] args){
        //personaje principal Arturo
        Arturo arturo = new Arturo("Arturo",100,5);
        Cliente cliente = new Cliente ("Cliente 1",80, false);
        arturo.caminar();
        arturo.cocinar();
        arturo.servir();

        //Ingredientes de la receta inicial
        Ingrediente tomate = new Ingrediente("tomate");
        Ingrediente Lechuga = new Ingrediente ("lechuga");
        Ingrediente cebolla = new Ingrediente("cebolla");
        IngredienteNolavable pan = new IngredienteNolavable("pan");
        IngredienteNolavable carne = new IngredienteNolavable("carne");
        IngredienteNolavable salsa = new IngredienteNolavable("salsa");

        //Receta 1 hamburguesa
        Receta hamburguesa = new Receta ("hamburguesa");
        hamburguesa.agregarIngrediente(pan);
        hamburguesa.agregarIngrediente(Lechuga);
        hamburguesa.agregarIngrediente(tomate);
        hamburguesa.agregarIngrediente(carne);
        hamburguesa.agregarIngrediente(cebolla);
        hamburguesa.agregarIngrediente(salsa);

        Lechuga.lavar();
        tomate.lavar();
        cebolla.lavar();
        carne.cocinar();
        hamburguesa.mostrarReceta();
        cliente.esperarComida();
        cliente.Pedidorecibido();



    }

}
