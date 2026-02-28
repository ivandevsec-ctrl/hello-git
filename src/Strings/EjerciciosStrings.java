package Strings;

public class EjerciciosStrings {
    static void main(String[] args) {
        // 1. Concatena dos cadenas de texto.
    String nombre="Ivan";
    String hubicacion="Av. Los Olivos";
        System.out.println("Hola me llamo "+nombre+" y vivo en "+hubicacion);
        // 2. Muestra la longitud de una cadena de texto.
        System.out.println(nombre+" "+hubicacion);
        System.out.println(nombre.length()+"     "+hubicacion.length());
        // 3. Muestra el primer y último carácter de un string.
        System.out.println("El primer caracter del nombre es:"+nombre.charAt(0));
        System.out.println("El ultimo caracter de la hubicacion es:"+hubicacion.charAt(hubicacion.length()-1));
        // 4. Convierte a mayúsculas y minúsculas un string.
        System.out.println(hubicacion);
        System.out.println(hubicacion.toUpperCase());
        System.out.println(nombre);
        System.out.println(nombre.toLowerCase());
        // 5. Comprueba si una cadena de texto contiene una palabra concreta.
        System.out.println("Hola, Mundo en Java".toUpperCase().contains("JAVA"));
        // 6. Formatea un string con un entero.
            var age = 34;
        System.out.println(String.format("Hola, mi nombre es "+nombre+" y tengo %d años",age));
        // 7. Elimina los espacios en blanco al principio y final de un string.
        System.out.println(" Hola, Mundo en Java ".trim());

        // 8. Sustituye todos los espacios en blanco de un string por un guión (-).
        System.out.println("Hola me llamo "+nombre+" y vivo en "+hubicacion);
        System.out.println(("Hola me llamo "+nombre+" y vivo en "+hubicacion).replace(" ", "-"));

        // 9. Comprueba si dos strings son iguales.
        System.out.println(nombre.equals("Ivan"));
        System.out.println(hubicacion.equals("Villa Salome"));

        // 10. Comprueba si dos strings tienen la misma longitud.
        String Palabra1="Desarrollador";
        String Palabra2="Sputnik";
        String Palabra3="Programadores";

        boolean MismoTamaño1 = Palabra1.length() == Palabra3.length();
        boolean MismoTamaño2 = Palabra1.length() == Palabra2.length();

        System.out.println("'"+Palabra1+"'"+"' y '"+"'"+Palabra3+"'"+"Tiene la misma longitud: "+MismoTamaño1);
        System.out.println("'"+Palabra1+"'"+"' y '"+"'"+Palabra2+"'"+"Tiene la misma longitud: "+MismoTamaño2);

    }
}
