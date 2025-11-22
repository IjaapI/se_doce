package semana.pkg12p;

import java.util.*;

public class Semana12p {


    public static void main(String[] args) {


        System.out.println("SEQUENCED COLLECTION (Lista ordenada):");

        SequencedCollection<Producto> productos = new ArrayList<>();

        productos.add(new Producto("Laptop", 3500));
        productos.add(new Producto("Mouse", 80));
        productos.add(new Producto("Teclado", 120));
        productos.addFirst(new Producto("Audifonos", 150));
        productos.addLast(new Producto("Monitor", 900));
        
        System.out.println("Coleccion completa: " + productos);

        

        System.out.println("\nRECORRIENDO CON ITERATOR:");
        
        Iterator<Producto> it = productos.iterator();
        while (it.hasNext()) {
            System.out.println("Producto: " + it.next());
        }

        System.out.println("\nOPERACIONES BASICAS CON COLECCIONES:");

        System.out.println("Tamaño: " + productos.size());
        System.out.println("Coleccion vacia? " + productos.isEmpty());

        boolean existe = productos.stream().anyMatch(p -> p.getNombre().equals("Mouse"));
        System.out.println("Existe producto 'Mouse'? " + existe);

        productos.removeFirst();
        productos.removeLast();
        System.out.println("Despues de eliminar primero y ultimo: " + productos);

        System.out.println("\n MODIFICANDO CON LISTITERATOR:");

        ListIterator<Producto> itMod = ((List<Producto>) productos).listIterator();
        while (itMod.hasNext()) {
            Producto p = itMod.next();
            if (p.getNombre().equals("Mouse")) {
                itMod.set(new Producto("Mouse Gamer", 120));
            }
        }
        System.out.println("Coleccion despues de modificar: " + productos);
        
    }
    
}
