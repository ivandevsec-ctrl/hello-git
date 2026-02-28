package Bucles;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

public class Loops {
    static void main(String[] args) {
        // Loops

        // - for controlado por contador
        for (int index =1;index <= 5; index++){
            System.out.println("Hola, Java!");
        }

        String [] names={"Ivan","Eddy","Mamani","Chacon"};
        for (int index =0;index < names.length; index++){
            System.out.println(names[index]);
        }

        //for-each
        for (String name:names){
            System.out.println(name);
        }
        HashSet<Integer> numbers = new HashSet<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(5);
        for (Integer number:numbers){
            System.out.println(number);
        }

        HashMap<String,String> emails = new HashMap<>();
        emails.put("Ivan","ivanemp007@gmail.com");
        emails.put("Eddy","Eddyemp007@gmail.com");
        emails.put("Mamani","mamemp007@gmail.com");
        emails.put("Patty","pattemp007@gmail.com");
        for (Map.Entry<String,String>email: emails.entrySet()){
            System.out.println(email);
            System.out.println(email.getKey());
            System.out.println(email.getValue());
        }

        //- while
        int index =0;
        while (index<5){
            System.out.println("Hola, Java!");
            index++;
        }
        index=0;
        while (index< names.length){
            System.out.println(names[index]);
            index++;
        }
        index=0;
        boolean find = false;
        while (!find){
            System.out.println(names[index]);
            if (names[index].equals("Ivan")){
                find=true;
            }
            index++;
        }

        //-do while
        index =0;
        do {
            System.out.println("Hola, Java!");
            index++;
        }while (index<0);

        // control de bucles

        //-break
        for (String name:names){
            if (name.equals("Eddy")){
                break;
            }
            System.out.println(name);
        }

        //continue

        for (int i =0;i < 5; i++){
            if (i==3){
                continue;
            }
            System.out.println(i);
        }




    }
}
