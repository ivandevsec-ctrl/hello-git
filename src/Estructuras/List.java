package Estructuras;

import java.util.ArrayList;

public class List {
    static void main(String[] args) {
        //ArrayList
//        Declaracion y creacion
        ArrayList<String> names = new ArrayList<>();
        var numbers = new ArrayList<Integer>();

//        Operaciones
        //tamaño
        System.out.println(names.size());
        //añadir elementos
        names.add("Ivan");
        names.add("Eddy");
        names.add("Mamani");
        System.out.println(names.size());

        //acceder elementos
        System.out.println(names.getFirst());
        System.out.println(names.get(1));
        System.out.println(names.getLast());

        //modificar elementos
        names.set(2,"ivanemp007@gmail.com");
        System.out.println(names.getLast());

        //Elimina Elementos
        names.remove(2);
        //System.out.println(names.get(2)); error
        System.out.println(names.size());
    // buscar elementos

        System.out.println(names.contains("Ivan"));
        System.out.println(names.contains("ivanemp007@gmail.com"));

        //limpiar arrayList
        names.clear();
        System.out.println(names.size());
    }
}
