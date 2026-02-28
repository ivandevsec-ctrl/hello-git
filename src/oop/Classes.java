package oop;

public class Classes {
    static void main(String[] args) {

        var person1 = new Person("Ivan",-29,"3453212");


//        person.name="Ivan";
//        person.age=35;



        person1.sayHello();
        person1.name="Ivan Eddy";

        System.out.println(person1.getId());

        person1.setAge(29);
        System.out.println(person1.getAge());

        var person2 = new Person("Eddy",25,"123456");
        person2.sayHello();
    }
}
