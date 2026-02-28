package Strings;

public class Strings {
    static void main(String[] args) {
        //cadenas de texto

        String name="Ivan";
        var apellido=new String("Mamani");
        //concatenacion
        System.out.println(name+" "+apellido);


        //TAMAÑO longitud
        System.out.println(name.length() +"      "+apellido.length());

        //obtener caracter
        System.out.println(name.charAt(3));
        System.out.println(name.charAt(name.length()-1));

        //SUBCADENA (PARTE DE LA CADENA UN TROSO)
        System.out.println(name.substring(2));
        System.out.println(apellido.substring(2,5));

        //MAYUSCULAS Y MINUSCULAS
        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());

        System.out.println(name);

        //comprobar si contiene
        //buscar parametros en un documento

        System.out.println("hola Java".toUpperCase().contains("AVA"));


        //COMPARACION
        System.out.println(name.equals("Ivan"));
        System.out.println(name.equals("ivan"));
        System.out.println(name.equalsIgnoreCase("ivan"));

        // == vs equals
        var a="pepe";
        var b="pepe";
        var c= new String("pepe");
        System.out.println(a==b);
        System.out.println(a==c);
        System.out.println(a.equals(c));

        //limpiar modificar
        //trim
        System.out.println(" Hola, me llamo Ivan ".trim());

        //remplazar(replace)
        System.out.println(" Hola, me llamo Ivan ".replace(" ",""));
        System.out.println(" Hola, me llamo Ivan ".replace("Ivan","Eddy"));

        //format
        var age = 33;
        System.out.println(String.format(" Hola, me llamo %s. Tengo %d ", name,age));


    }
}
