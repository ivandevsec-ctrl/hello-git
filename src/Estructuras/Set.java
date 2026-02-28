package Estructuras;

import java.util.HashSet;

public class Set {
    static void main(String[] args) {
//        Declaracion y Creacion

        HashSet<String> names = new HashSet<>();
        var numbers = new HashSet<Integer>();

//        Tamaño

        System.out.println(names.size());
//        Añadir Elementos

        names.add("Ivan");
        names.add("Eddy");
        names.add("Mamani");
        names.add("ivanemp007@gmail.com");

        numbers.add(1);
        numbers.add(2);
        numbers.add(3);

        System.out.println(names.size());
        System.out.println(names);

        //Eliminar Elementos

        names.remove("Ivan");
        System.out.println(names.size());

        //buscar Elementos

        System.out.println(names.contains("Ivan"));
        System.out.println(names.contains("ivanemp007@gmail.com"));

// Añadir varias veces un mismo elemento no se puede

        System.out.println(names);
        names.add("Ivan");
        names.add("Ivan");
        names.add("Ivan");
        System.out.println(names);
    //Conjuntos

        //names.addAll(numbers);Error

        var Countries = new HashSet<String>();

        Countries.add("Bolivia");
        Countries.add("España");
        Countries.add("Argentina");
        Countries.add("Mamani");

        names.addAll(Countries);

        System.out.println(names);

//        names.removeAll(Countries);

        System.out.println(names);
        names.retainAll(Countries);
        System.out.println(names);

    }
}
