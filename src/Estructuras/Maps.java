package Estructuras;

import java.util.HashMap;

public class Maps {
    static void main(String[] args) {

        //Declaracion y Creacion

        HashMap<String,String> names = new HashMap<>();
        var numbers = new HashMap<Integer,String>();

        //Tamaño

        System.out.println(names.size());

        //Añadir Elementos

        names.put("Ivan","ivanemp@gmail.com");
        names.put("Eddy","ivanreposa@gmail.com");
        names.put("Mamani","mam@gmail.com");

        System.out.println(names.size());
        System.out.println(names);

        //Acceder a los Elementos

        System.out.println(names.get("Ivan"));
        System.out.println(names.get("Dev"));

        //Verificar elementos
        System.out.println(names.containsKey("Ivan"));
        System.out.println(names.containsKey("Dev"));
        System.out.println(names.containsValue("ivanreposa@gmail.com"));

        //eliminar elementos

        System.out.println(names.remove("Ivan"));
        System.out.println(names.remove("Eddy"));
        System.out.println(names);

        //Limpiar HashMap

        names.clear();
        System.out.println(names);

        //Modificacion de elementos

        names.put("Ivan","ivanemp007@gmail.com");
        System.out.println(names);

        names.put("Ivan","ivanemp008@gmail.com");
        System.out.println(names);

        names.replace("Eddy","eddy@gmail.com");//reemplaza el valor si existe
        System.out.println(names);

        names.putIfAbsent("Eddy","eddy8@gmail.com");//insertalo solo si no existe
        System.out.println(names);

        //otras operaciones
        System.out.println(names.isEmpty());
        System.out.println(names.values());
        var values = names.values();
        System.out.println(values);


    }
}
