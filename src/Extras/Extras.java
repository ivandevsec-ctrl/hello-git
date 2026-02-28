package Extras;

import oop.Classes;
import oop.Person;

import java.util.Locale;
import java.util.Scanner;

public class Extras {
    static String globalName="Ivan Eddy";

    static void main(String[] args) {
        //extras

        //null

        String name = "ivan";
        name = null;

        if (name != null) {
            System.out.println(name.toLowerCase());
        }

        //import

        new Person("Ivan", 29, "1");
        new Classes();


        //Scanner
        var scanner = new Scanner(System.in);
        System.out.println("Introduce tu edad: ");
        var age = scanner.nextInt();
        System.out.println("La edad es: " + age);


        //Scope: variables globales y locales

        test();

    }


    public static void test(){
        System.out.println(globalName);
    }
}
