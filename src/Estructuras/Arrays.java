package Estructuras;

public class Arrays {
    static void main(String[] args) {
//        declaracion y creacion
        int[] numbers = new int[3];
        System.out.println(numbers.length);

        String [] names = {"Ivan","eddy","Mamani"};
        System.out.println(java.util.Arrays.toString(names));

        //acceso
        System.out.println(numbers[0]);
        System.out.println(names[0]);

        System.out.println((new String[3])[0]);
//      modificacion
        numbers[0]=1;
        numbers[1]=10;
        System.out.println(numbers[0]);
        System.out.println(numbers[1]);

        //numbers[3]=2; error


        System.out.println(names[2]);
        names[2]="ivanemp007@gmail.com";
        System.out.println(names[2]);

        System.out.println(names.length);
        names[2] =null;
        System.out.println(names[2]);
        System.out.println(names.length);

        //numbers[2]=null;error

        boolean[] booleans = new boolean[5];
        System.out.println(booleans[4]);



    }
}
