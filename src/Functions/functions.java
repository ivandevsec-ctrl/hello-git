package Functions;

import java.util.ArrayList;
import java.util.Arrays;

public class functions {
    static void main(String[] args) {

        //Funciones
        for (int index =1;index <= 5; index++){
        sendEmail();
        }
        //.....
        sendEmail();

        sendEmailToUser("ivanemp007@gmail.com");
        sendEmailToUser("ivanemp007@gmail.com","Ivan");

        var user = new ArrayList<>(Arrays.asList("Ivan@gmail.com","Eddy@gmail.com"));
        sendEmailToUser(user);

       var state= sendEmailWhitState("Ivan@gmail.com");
        System.out.println(state);

        System.out.println(sendEmailWhitState(""));
    }

//    Funciones sin parametros ni retorno

    public static void sendEmail(){
        System.out.println("Se envia el email");

    }

   // funciones con parametros

   public static void sendEmailToUser(String email){
       System.out.println("Se envia el email a "+email);

   }

   //Sobrecarga de funciones
   public static void sendEmailToUser(String email, String name){
       System.out.println("Se envia el email a "+name+ " ("+ email+" )");

   }


    public static void sendEmailToUser(ArrayList<String> emails){
        for (String email:emails) {
            sendEmailToUser(email);
        }
    }

    //funciones con retorno

    public static boolean sendEmailWhitState(String email){
       if (email.isEmpty()){
           return false;
       }

        System.out.println("Se envia el email a "+email);
        return true;

    }
}
