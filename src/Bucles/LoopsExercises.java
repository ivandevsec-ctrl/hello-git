package Bucles;

import java.util.*;

public class LoopsExercises {
    static void main(String[] args) {

        // 1. Imprime los números del 1 al 10 usando while.
        int index=1;
        while (index<=10){
            System.out.println( index);
            index++;
        }
        // 2. Usa do-while para mostrar todos los valores de un ArrayList.
        ArrayList<String> names = new ArrayList<>();
        names.add("Ivan");
        names.add("Eddy");
        names.add("Mamani");
        names.add("Malu");
        index =0;
        do {
            System.out.println(names.get(index));
            index++;
        }while (index<names.size());
        // 3. Imprime los múltiplos de 5 del 1 al 50 usando for.
        for (int i =5;i <= 50; i+=5){
            System.out.println(i);
        }
        // 4. Recorre un Array de 5 números e imprime la suma total.
        int[] numbers = new int[5];
        numbers[0]=1;
        numbers[1]=3;
        numbers[2]=6;
        numbers[3]=9;
        numbers[4]=12;
        //numbers[5]=15;
        System.out.println("tamaño del array: "+numbers.length);
        System.out.println(Arrays.toString(numbers));
        int s=0;
        for (Integer number:numbers){
             s+=number;

        }
        System.out.println("La Suma de los valores del array es: "+s);

        // 5. Usa un for para recorrer un Array y mostrar sus valores.
        String [] namess={"Ivan","Eddy","Mamani","Chacon"};
        for (int x =0;x < namess.length; x++){
            System.out.println(namess[x]);
        }
        // 6. Usa for-each para recorrer un HashSet y un HashMap.
        HashSet<Integer> numbrs = new HashSet<>();
        numbrs.add(1);
        numbrs.add(2);
        numbrs.add(3);
        numbrs.add(4);
        numbrs.add(5);
        for (Integer number:numbrs){
            System.out.println(number);
        }

        HashMap<String,String> emails = new HashMap<>();
        emails.put("Ivan","ivanemp007@gmail.com");
        emails.put("Eddy","Eddyemp007@gmail.com");
        emails.put("Mamani","mamemp007@gmail.com");
        emails.put("Patty","pattemp007@gmail.com");
        for (Map.Entry<String,String>email: emails.entrySet()){
            System.out.println(email);
            //System.out.println(email.getKey());
           // System.out.println(email.getValue());
        }
        // 7. Imprime los números del 10 al 1 (descendiente) con un bucle for.

        for (int z=10;z>0;z--){
            System.out.println(z);
        }
        // 8. Usa continue para saltar los múltiplos de 3 del 1 al 20.
        for (int i =1;i <= 20; i++){
            if (i % 3 == 0){
                continue;
            }
            System.out.println(i);
        }
        // 9. Usa break para detener un bucle cuando encuentres un número negativo en un
        // array.
        int[] mixedNumbers = { 5, 12, 8, -3, 15, 20 };

        for (int i = 0; i < mixedNumbers.length; i++) {
            System.out.println("Verificando número: " + mixedNumbers[i]);
            if (mixedNumbers[i] < 0) {
                System.out.println("¡Número negativo encontrado: " + mixedNumbers[i] + "!");
                System.out.println("Deteniendo el bucle...");
                break;
            }
        }
        // 10. Crea un programa que calcule el factorial de un número dado.

        int numberForFactorial = 5;
        long factorial = 1;

        System.out.println("Calculando el factorial de " + numberForFactorial + ":");
        for (int i = 1; i <= numberForFactorial; i++) {
            factorial *= i;
            System.out.println(i + "! = " + factorial);
        }
        System.out.println("El factorial de " + numberForFactorial + " es: " + factorial);
    }
}
