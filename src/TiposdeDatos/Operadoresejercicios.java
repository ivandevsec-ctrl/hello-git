package TiposdeDatos;

public class Operadoresejercicios {
    static void main(String[] args) {
        // 1. Crea una variable con el resultado de cada operación aritmética.
                int a=40;
                int b=8;
                int suma=a+b;
                int resta=a-b;
                int multiplicacion=a*b;
                int division=a/b;
                int modulo =a%b;
                System.out.println("la suma de "+a+" y "+b+" es: "+suma);
                System.out.println("la resta de "+a+" y "+b+" es: "+resta);
                System.out.println("la multiplicacion de "+a+" y "+b+" es: "+multiplicacion);
                System.out.println("la division de "+a+" y "+b+" es: "+division);
                System.out.println("el modulo de "+a+" y "+b+" es: "+modulo);

        // 2. Crea una variable para cada tipo de operación de asignación.
        System.out.println("\n OPERADORES DE ASIGNACION");
        int x=20;
        System.out.println("valor inicial de x: " +x);
        x+=6;
        System.out.println("x+=6: "+x);
        x-=4;
        System.out.println("x-=4: "+x);
        x*=2;
        System.out.println("x*=2: "+x);
        x/=5;
        System.out.println("x/=5: "+x);
        x%=10;
        System.out.println("x%=10: "+x);

        // 3. Imprime 3 comparaciones verdaderas con diferentes operadores de
        // comparación.
        System.out.println("\n OPERADORES DE COMPARACION VERDADERAS");
        System.out.println("2==2 :"+(2 == 2));
        System.out.println("2!=20 :"+(2 != 20));
        System.out.println("4>2 :"+(4 > 2));



        // 4. Imprime 3 comparaciones falsas con diferentes operadores de comparación.
        System.out.println("\n OPERADORES DE COMPARACION FALSAS");

        System.out.println("4 > 4: "+(4>4));
        System.out.println("1>=5: "+(1>=5));
        System.out.println("3 < 2 : "+(3<2));
        System.out.println("8 <= 5 :"+(8<=5));

        // 5. Utiliza el operador lógico and.
        System.out.println("\n=== OPERADOR LÓGICO AND (&&) ===");
        int edad = 25;
        boolean tieneLicencia = true;
        boolean puedeManejar = edad >= 18 && tieneLicencia;
        System.out.println("Edad: " + edad + ", Tiene licencia: " + tieneLicencia);
        System.out.println("¿Puede conducir? " + puedeManejar);

        System.out.println("true && true: " + (true && true));
        System.out.println("true && false: " + (true && false));
        // 6. Utiliza el operador lógico or.
        System.out.println("\n=== OPERADOR LÓGICO OR (||) ===");
        boolean isWeekend = true;
        boolean isVacation = false;
        boolean canRest = isWeekend || isVacation;
        System.out.println("Es fin de semana: " + isWeekend + ", Es vacaciones: " + isVacation);
        System.out.println("¿Puede descansar? " + canRest);

        System.out.println("false || true: " + (false || true));
        System.out.println("false || false: " + (false || false));
        // 7. Combina ambos operadores lógicos.
        System.out.println("\n=== COMBINANDO AND Y OR ===");
        int temperature = 25;
        boolean isSunny = true;
        boolean isRaining = false;

        boolean isGoodWeather = (temperature > 20 && isSunny) || !isRaining;
        System.out.println("Temperatura: " + temperature + "°C, Soleado: " + isSunny + ", Llueve: " + isRaining);
        System.out.println("¿Es buen clima? " + isGoodWeather);

        // Ejemplo con precedencia
        boolean result = true || false && false; // AND tiene precedencia sobre OR
        System.out.println("true || false && false: " + result);

        // 8. Añade alguna negación.

        System.out.println("\n=== OPERADOR DE NEGACIÓN (!) ===");
        boolean isRainingNow = false;
        boolean isNotRaining = !isRainingNow;
        System.out.println("Está lloviendo: " + isRainingNow);
        System.out.println("NO está lloviendo: " + isNotRaining);

        int number = 7;
        boolean isEven = number % 2 == 0;
        boolean isOdd = !isEven;
        System.out.println("El número " + number + " es par: " + isEven);
        System.out.println("El número " + number + " es impar: " + isOdd);
        // 9. Imprime 3 ejemplos de uso de operadores unarios.
        System.out.println("\n=== OPERADORES UNARIOS ===");
        int num = 5;

        // Positivo y negativo
        System.out.println("Número original: " + num);
        System.out.println("Positivo: " + (+num));
        System.out.println("Negativo: " + (-num));

        // Pre-incremento y post-incremento
        int counter = 10;
        System.out.println("Contador inicial: " + counter);
        System.out.println("Pre-incremento (++counter): " + (++counter));
        System.out.println("Post-incremento (counter++): " + (counter++));
        System.out.println("Valor final del contador: " + counter);

        // Pre-decremento y post-decremento
        int value = 8;
        System.out.println("Valor inicial: " + value);
        System.out.println("Pre-decremento (--value): " + (--value));
        System.out.println("Post-decremento (value--): " + (value--));
        System.out.println("Valor final: " + value);
        // 10. Combina operadores aritméticos, de comparación y lógicos.
        System.out.println("\n=== COMBINANDO DIFERENTES OPERADORES ===");
        int price = 100;
        int discount = 15;
        boolean isVipClient = true;
        boolean isPurchaseOver50 = true;

        int discountedPrice = price - (price * discount / 100);
        boolean appliesExtraDiscount = isVipClient && isPurchaseOver50;
        int extraDiscount = appliesExtraDiscount ? 10 : 0;
        int finalPrice = discountedPrice - extraDiscount;

        System.out.println("Precio original: $" + price);
        System.out.println("Descuento: " + discount + "%");
        System.out.println("Es cliente VIP: " + isVipClient);
        System.out.println("Compra mayor a $50: " + isPurchaseOver50);
        System.out.println("Precio con descuento: $" + discountedPrice);
        System.out.println("¿Aplica descuento extra? " + appliesExtraDiscount);
        System.out.println("Precio final: $" + finalPrice);

        // Ejemplo complejo con múltiples operadores
        int a1 = 10, b1 = 5, c1 = 3;
        boolean complexResult = (a1 + b1) > c1 * 4 && !(a1 % 2 == 0 && b1 < 10) || c1 != 3;
        System.out.println("\nOperación compleja:");
        System.out.println("a1=" + a1 + ", b1=" + b1 + ", c1=" + c1);
        System.out.println("(a1 + b1) > c1 * 4 && !(a1 % 2 == 0 && b1 < 10) || c1 != 3");
        System.out.println("Resultado: " + complexResult);
    }
}
