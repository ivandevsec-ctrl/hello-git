package Operadores;

public class Operadores {
    static void main(String[] args) {

        //operadores

        //aritmeticos

        var a=5;
        var b=3;

        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(a/b);
        System.out.println(a%b);


        //ASIGNACION
        a = b;
        System.out.println(a);

        a = b*2;
        System.out.println(a);

        a += 1;// a= a+1
        System.out.println(a);

        a -= 1;
        System.out.println(a);
        a *= 2;
        System.out.println(a);

        a /= 2;
        System.out.println(a);

        a %= 2;
        System.out.println(a);

        //COMPARACION(RELACIONALES)

        System.out.println(a == b);
        System.out.println(a == 0);

        System.out.println(a != b);
        System.out.println(a > b);
        System.out.println(a >= b);
        System.out.println(a < b);
        System.out.println(a <= b);


        //logicos

        System.out.println(true && true);
        System.out.println(true && false);
        System.out.println(false && true);
        System.out.println(false && false);

        System.out.println(3>2 && 5==2);

        //O(OR)

        System.out.println(true || true);
        System.out.println(true || false);
        System.out.println(false || true);
        System.out.println(false || false);

        System.out.println(3>2 || 5==2);

        //no(NOT)
        System.out.println(!true);
        System.out.println(!false);

        System.out.println(!(3>2) || 5==2);


        // unarios
        System.out.println(+b);
        System.out.println(-b);
        System.out.println(++b);
        System.out.println(b++);
        System.out.println(b);
        System.out.println(--b);
        System.out.println(b--);
        System.out.println(b);
    }
}
