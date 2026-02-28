package Estructuras;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class StructuresExercises {
    static void main(String[] args) {
        // 1. Crea un Array con 5 valores e imprime su longitud.

        int [] numbers =new int[5];
        System.out.println("El tamaño de el vector numbers: "+ numbers.length);

        String [] names ={"Ivan","Eddy","Mamani","Patty","Ok"};
        System.out.println("El tamaño del vector names: "+names.length);


        // 2. Modifica uno de los valores del Array e imprime el valor del índice antes
        // y después de modificarlo.
        System.out.println("\nAntes de Modificar:");
        System.out.println(Arrays.toString(names));
        names[0]="ivanemp007@gmail.com";
        System.out.println("\nDespues de modificar:");
        System.out.println(Arrays.toString(names));

        // 3. Crea un ArrayList vacío.

        var lastnames = new ArrayList<String>();
        System.out.println("Tamaño del ArrayList: "+lastnames.size());

        // 4. Añade 4 valores al ArrayList y elimina uno a continuación.
        lastnames.add("Mamani");
        lastnames.add("Patty");
        lastnames.add("Chacon");
        lastnames.add("Lobos");
        System.out.println("\nDespues de agregar Valores: "+lastnames);
        lastnames.remove("Lobos");
        System.out.println("ArrayList Despues de remover un valor: "+lastnames);

        // 5. Crea un HashSet con 2 valores diferentes.
        var colors= new HashSet<String>();
        colors.add("Amarillo");
        colors.add("Rojo");
        System.out.println("HashSet con dos valores diferentes: "+colors);
        System.out.println("Tamaño del HashSet: "+colors.size());

        // 6. Añade un nuevo valor repetido y otro sin repetir al HashSet.
        System.out.println("\nAñadiendo dos valores repetidos al HashSet: ");
        colors.add("verde");
        colors.add("verde");
        System.out.println("\nDespues de añadir dos valores repetidos (verde):"+colors);
        colors.add("Azul");
        System.out.println("\nDespues de añadir un valor diferente (Azul):"+colors);
        // 7. Elimina uno de los elementos del HashSet.
        colors.remove("verde");
        System.out.println("\nDespues de eliminar un valor (verde):"+colors);
        // 8. Crea un HashMap donde la clave sea un nombre y el valor el número de
        // teléfono. Añade tres contactos.

        var contacts =new HashMap<String,Integer>();
        contacts.put("ivan",78868796);
        contacts.put("Malu",64150596);
        contacts.put("Adrian",12345853);
        System.out.println("Contactos: "+contacts);
        System.out.println("tamaño del HashMap: "+contacts.size());

        // 9. Modifica uno de los contactos y elimina otro.
        System.out.println("Telefono de Ivan antes de modificar: "+contacts.get("ivan"));
        contacts.put("ivan",78868769);
        System.out.println("Telefono de Ivan despues de modificar: "+contacts.get("ivan"));
        contacts.remove("Adrian");
        System.out.println("Contactos despues de remover a Adrian: "+contacts);
        System.out.println("Tamaño: "+contacts.size());

        // 10. Dado un Array, transfórmalo en un ArrayList, a continuación en un HashSet
        // y finalmente en un HashMap con clave y valor iguales.
//        Array Principal
        String[] languages = {"Java","Python","C++","Kotlin","JavaScript","C#","Java"};
        System.out.println("Array Original: "+ Arrays.toString(languages));

//        Array to ArrayList

        ArrayList<String> languagelist = new ArrayList<>();
        for (String language:languages){
            languagelist.add(language);
        }
        System.out.println("ArrayList: "+languagelist);
        System.out.println("Tamaño del ArrayList: "+languagelist.size());

//        ArrayList to HashSet (Elimina Duplicados)

        HashSet<String> languagesSet = new HashSet<>(languagelist);
        System.out.println("HashSet (sin duplicados): " + languagesSet);
        System.out.println("Tamaño HashSet: " + languagesSet.size());

        // HashSet a HashMap (clave y valor iguales)

        HashMap<String, String> languagesMap = new HashMap<>();
        for (String language : languagesSet) {
            languagesMap.put(language, language);
        }
        System.out.println("HashMap (clave = valor): " + languagesMap);
        System.out.println("Tamaño HashMap: " + languagesMap.size());


// Ejemplos adicionales de operaciones
        System.out.println("\n=== OPERACIONES ADICIONALES ===");

        // Verificar si contiene elementos
        System.out.println("¿El ArrayList contiene 'Java'? " + languagelist.contains("Java"));
        System.out.println("¿El HashSet contiene 'PHP'? " + languagesSet.contains("PHP"));
        System.out.println("¿El HashMap contiene la clave 'Python'? " + languagesMap.containsKey("Python"));

        // Obtener valores
        System.out.println("Primer elemento del ArrayList: " + languagelist.getFirst());
        System.out.println("Último elemento del ArrayList: " + languagelist.getLast());
        System.out.println("Valor de 'Java' en el HashMap: " + languagesMap.get("Java"));

        // Verificar si están vacíos
        System.out.println("¿Está vacío el ArrayList? " + languagelist.isEmpty());
        System.out.println("¿Está vacío el HashSet? " + languagesSet.isEmpty());
        System.out.println("¿Está vacío el HashMap? " + languagesMap.isEmpty());
    }
}
