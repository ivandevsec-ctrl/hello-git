package HolaMundo;

public class EjerciciosParaIniciar {
    static void main(String[] args) {
        // 1. Declara una variable de tipo String y asígnale tu nombre.
        String nombre = "Ivan Eddy";
        System.out.println("Mi Nombre es:" + nombre);
        // 2. Crea una variable de tipo int y asígnale tu edad.
        int edad = 33;
        System.out.println("Tengo " + edad + " Años");
        // 3. Crea una variable double con tu altura en metros.
        double altura = 1.72;
        System.out.println("Mido " + altura + "metros");
        // 4. Declara una variable de tipo boolean que indique si te gusta programar.
        boolean MeGustaProgramar = true;
        System.out.println("¿Me gusta programar?" + MeGustaProgramar);
        // 5. Declara una constante con tu email.
        final String EMAIL = "ivanemp007@gmail.com";
        System.out.println("Mi email es:" + EMAIL);
        // 6. Crea una variable de tipo char y guárdale tu inicial.
        char inicial = 'I';
        System.out.println("la inicial de mi nombre es:" + inicial);
        // 7. Declara una variable de tipo String con tu localidad, y a continuación
        // cambia su valor y vuelve a imprimirla.
        String localidad = "La Paz";
        System.out.println("Mi Localidad es:" + localidad);
        localidad = "Samapa";
        System.out.println("Mi Localidad es:" + localidad);

        // 8. Crea una variable int llamada a, otra b, e imprime la suma de ambas.
        int a, b;
        a = 2;
        b = 2;
        int suma = a + b;
        System.out.println("La Suma de a=" + a + " mas b=" + b + " es igual a :" + suma);

        // 9. Imprime el tipo de dos variables creadas anteriormente.
        System.out.println("El tipo de localidad es :" + localidad.getClass().getSimpleName());
        System.out.println("El tipo de altura es:" + ((Object) altura).getClass().getSimpleName());
        // 10. Intenta declarar una variable sin inicializarla y luego asígnale un valor
        // antes de imprimirla.
        float numf;
        numf = 12.5F;
        System.out.println("El numero de coma flotante es :" + numf);
    }
}
