package Functions;

import java.util.ArrayList;
import java.util.Arrays;

public class FunctionExercises {
    static void main(String[] args) {
        // 1. Crea una función que imprima "¡Te doy la bienvenida al curso de Java desde
        // cero!".
        wellcome();

        // 2. Escribe una función que reciba un nombre como parámetro y salude a esa
        // persona.
        userWellcome("Ivan");
        // 3. Haz un método que reciba dos números enteros y devuelva su resta.
        int result=resta(5,4);
        System.out.println("El resultado de la resta es "+result);
        System.out.println("5-6 = "+resta(5,6));
        // 4. Crea un método que calcule el cuadrado de un número (n * n).
        int product = producto(2);
        System.out.println("el producto del numero es "+product);
        System.out.println("4² = "+producto(4));
        // 5. Escribe una función que reciba un número y diga si es par o impar.
        parImpar(6);
        parImpar(7);
        parImpar(8);
        // 6. Crea un método que reciba una edad y retorne true si es mayor de edad (y
        // false en caso contrario).
        var state =mayorDeEdad(20);
        System.out.println("¿Es mayor de edad? "+state);
        // 7. Implementa una función que reciba una cadena y retorne su longitud.
        String cadena ="Hola, Mundo en Java";
        System.out.println("El tamaño de la cadena "+cadena+ " es "+tamañoDelaCadena(cadena));
        System.out.println("El Tamaño de la cadena es: "+ tamañoDelaCadena("ivan"));
        // 8. Crea un método que reciba un array de enteros, calcula su media y lo
        // retorna.
            int [] numeros={1,2,3,4,5,6};
            double media =mediaArray(numeros);
            System.out.println("la media de la suma de los valores del array es: "+media);

        // 9. Escribe un método que reciba un número y retorna su factorial.
        System.out.println("El factorial del numero 5 es: "+numFactorial(5));
        int facres=numFactorial(6);
        System.out.println("El factorial del numero 6 es: "+ facres);
        // 10. Crea una función que reciba un ArrayList<String> y lo recorra mostrando
        // cada elemento.
        var user = new ArrayList<>(Arrays.asList("ivan","malu","max","ana","luz"));
        listArray(user);

    }
    // bienvenido
    public static void wellcome(){
        System.out.println("Bienvenido al curso de java desde cero");

    }
    //saludo a usuaio
    public static void userWellcome(String name){
        System.out.println("Bienvenido al curso de java desde cero "+name);

    }
    // resta
    public static int resta(int a, int b){
        int r=0;

        if (a>b){
           r=a-b;
            return r;
        }
        r=b-a;
        return r;
    }
    //producto
    public static int producto(int a){
        int p=0;


        p=a*a;
        return p;
    }
    //Par o impar
    public static void parImpar(int x){
        if (x%2==0){
            System.out.println("El numero "+x+" es Par");
        }else {
            System.out.println("El numero "+x+" es Impar" );
        }
    }
    //mayor de edad

    public static boolean mayorDeEdad(int e){
        if (e>=18){
            return true;
        }else {
            return false;
        }
    }
    //tamaño de la cadena

    public static int tamañoDelaCadena(String a){
        return a.length();
    }

    //media del array

    public static double mediaArray(int[] x){
        if (x.length == 0) {
            return 0.0;
        }

        int sum = 0;
        for (int number : x) {
            sum += number;
        }

        return (double) sum / x.length;
    }

    //factorial de un numero
    public static int numFactorial(int f){
        if (f<=1){
            return 1;
        }

        int factorial=1;
        for (int i = 1; i <= f; i++) {
            factorial *= i;

        }
        return factorial;
    }
    ///Arraylist
    public static void listArray(ArrayList<String> nombres){
        for (String nombre:nombres) {
            System.out.println("el valor es: "+nombre);
        }
    }
}
