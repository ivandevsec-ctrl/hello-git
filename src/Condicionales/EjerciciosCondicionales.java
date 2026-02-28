package Condicionales;

public class EjerciciosCondicionales {
    static void main(String[] args) {
        // 1. Establece la edad de un usuario y muestra si puede votar (mayor o igual a
        // 18).

            int age = 17;
        System.out.println("Edad:"+age);
        if (age >18){

            System.out.println("El usuario es mayor de edad, esta habilitado para votar");

        } else if (age == 18) {
            System.out.println("El usuario acaba de cumplir 18, puede votar");

        } else {
            System.out.println("El usuario es menor de edad, no esta habilitado para votar");
        }

        // 2. Declara dos números y muestra cuál es mayor, o si son iguales.
        int num1=18;
        int num2=20;
        System.out.println("El numero "+num1+" "+"y "+"el numero "+num2);
        if (num1>num2){
            System.out.println("El numero "+num1+ "es mayor q el numero "+num2);
        } else if (num1==num2) {
            System.out.println("Los numeros son iguales ");
        }else {
            System.out.println("El numero "+num2+ " es mayor q el numero "+num1);
        }
        // 3. Dado un número, verifica si es positivo, negativo o cero.
        int num=0;
        System.out.println("El numero :"+num);
        if (num>0){
            System.out.println("El numero es positivo");
        } else if (num<0) {
            System.out.println("El numero es negativo");
        }else {
            System.out.println("El numero es cero");
        }
        // 4. Crea un programa que diga si un número es par o impar.
            int num3=6;
        System.out.println("el numero a verificar: "+num3);
        if (num3 %2 == 0){
            System.out.println("El numero "+num3+ " es par");
        }else {
            System.out.println("El numero "+num3+ " es impar");
        }
        // 5. Verifica si un número está en el rango de 1 a 100.
        int num4 = 56;
        System.out.println("Numero: "+num4);
        if (num4>=1 && num4 <=100){
            System.out.println("El numero "+num4+" se encuentra en el rango de 1 a 100");
        }else {
            System.out.println("El numero "+num4+" no se encuentra en el rango de 1 a 100");
        }
        // 6. Declara una variable con el día de la semana (1-7) y muestra su nombre con
        // switch.
        var dia =7;
        System.out.println("dia de la semana :"+dia);
        switch (dia){
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;
            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sabado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Dia invalido, debe ser un numero del 1 al 7");
        }
        // 7. Simula un sistema de notas: muestra "Sobresaliente", "Aprobado" o
        // "Suspenso" según la nota (0-100).
        int nota = 90;
        System.out.println("Nota: "+nota);
        if (nota>=90 && nota <=100){
            System.out.println("Sobresaliente");
        } else if (nota>=70 && nota<90) {
            System.out.println("Aprobado");

        } else if (nota>0 && nota<70) {
            System.out.println("Reprobo");
        }else {
            System.out.println("Nota invalida debe estar en el ango de 0 a 100");
        }
        // 8. Escribe un programa que determine si puedes entrar al cine: debes tener al
        // menos 15 años o ir acompañado.
        int edad=10;
        boolean acompañado=true;
        System.out.println("Edad "+edad);
        System.out.println("¿Esta acompañado? :"+acompañado);
        if (edad>=15 || acompañado){
            System.out.println("puede entrar al cine");
        } else {
            System.out.println("No puede entrar al cine");

        }
        // 9. Crea un programa que diga si una letra es vocal o consonante.
        char letra ='z';
        char minuscula = Character.toLowerCase(letra);
        if (minuscula=='a'||minuscula=='e'||minuscula=='i'||minuscula=='o'||minuscula=='u'){
            System.out.println("La letra '"+letra+"' es una vocal");
        } else if (Character.isLetter(minuscula)) {
            System.out.println("La letra '"+letra+"' es una consonante");
        }else {
            System.out.println("'"+letra+"' no es una letra valida");
        }
        // 10. Usa tres variables a, b, c y muestra cuál es el mayor de las tres.
        var a =10;
        var b =14;
        var c =12;
        System.out.println("Variables: a = "+a+", b = "+b+", c = "+c);
        if (a>=b && a>=c){
            System.out.println("El mayor es a = "+a);
        } else if (b>=a && b>=c) {
            System.out.println("El mayor es b = "+b);
        }else {
            System.out.println("El mayor es c = "+c);
        }
        System.out.println(5>3);
    }
}
