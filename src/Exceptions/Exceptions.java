package Exceptions;

public class Exceptions {
    static void main(String[] args) {

        //manejo de excepciones
        //try catch

        try {
            var result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e);
        }

        //try con multiples catch

        try {
            var result = 10 / 5;
            System.out.println(result);

            var name ="Ivan";
            name = null;
            System.out.println("Name: "+name.toUpperCase());
        } catch (ArithmeticException e) {
            System.out.println("Cuidado con dividir algo que no puedes: " + e);
        } catch (NullPointerException e){
            System.out.println("ha ocurrido un null pointer exception");

        } catch (Exception e) {

            System.out.println("Se ha producido un error no esperado");
        }

        //  finally

        try {
            var result = 10 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Error: " + e);
        }finally {
            System.out.println("fin del bloque try-catch");
        }


        //throw

        var throwExample= new ThrowExample();

        try {
            throwExample.checkAge(15);
        }catch (IllegalArgumentException e){
            System.out.println("Error revisando la edad: "+e.getMessage());
        }


        //Excepción personalizada

        try {
            throwExample.checkScore(450);
        } catch (CustomException e) {
            System.out.println("Error revisando la puntuación: "+e.getMessage());
        }


        System.out.println("Fin");
    }
}
