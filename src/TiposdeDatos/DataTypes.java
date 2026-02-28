package TiposdeDatos;

public class DataTypes {
    static void main(String[] args) {

        //tipos de datos primitivos
        int myInt=37;
        System.out.println(myInt);

        double myDouble=1.77;
        System.out.println(myDouble);

        //float, long, byte

        char myChar='a';
        System.out.println(myChar);

        boolean myBoolean= true;
        myBoolean = false;
        System.out.println(myBoolean);

        String myString="Hola, Java";
        System.out.println(myString);



        //tipo de dato en tiempo de compilacion
        System.out.println(myString.getClass().getSimpleName());


    }
}
