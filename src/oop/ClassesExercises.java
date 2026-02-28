package oop;

import java.util.ArrayList;

public class ClassesExercises {
    static void main(String[] args) {


        // 1. Crea una clase Book con atributos title y author. Crea un objeto y muestra
        // sus datos.
        Book libro1 = new Book();
        libro1.title = "El caballero de los 7 reinos";
        libro1.author = "George R. R. Martin";
        libro1.showInfo();


        // 2. Crea una clase Dog con un método bark() que imprima su sonido.
        Dog dog1 = new Dog("Krypto");
        dog1.Bark();
        // 3. Añade un constructor a la clase Book que reciba title y author.
        Book libro2 = new Book("1984", "George Orwell");
        libro2.showInfo();
        // 4. Crea una clase Car con atributos brand y model y un método showData().
        Car coche1 = new Car("BMW", "Suizo");
        coche1.showData();
        // 5. Crea una clase Student con atributo score y un método que diga si aprobó
        // (mayor o igual a 60).
        Student student1 = new Student("Ivan", 90);
        student1.chekPassed();
        Student student2 = new Student("Max", 50);
        student2.chekPassed();
        // 6. Crea una clase BankAccount con atributo balance y un método deposit() que
        // sume el saldo.
        BankAccount acount1 = new BankAccount("12345", 1000.0);
        acount1.showBalance();
        acount1.deposit(1000);
        acount1.showBalance();
        // 7. Crea una clase Rectangle con métodos para calcular el área y el perímetro.
        rectangle rectangulo1 = new rectangle(5.0, 3.0);
        rectangulo1.showCalculations();
        // 8. Crea una clase Worker que reciba nombre y salario, y un método para
        // mostrar su salario.
        worker trabajador1 = new worker("Ivan", 3300);
        trabajador1.showSalary();
        // 9. Crea varios objetos Person y guárdalos en un ArrayList.
        ArrayList<people> people = new ArrayList<>();

        people.add(new people("Ivan Eddy", 29));
        people.add(new people("Malu Chacon", 24));
        people.add(new people("Max Espada", 30));

        System.out.println("Lista de personas:");
        for (people person : people) {
            person.sayHellow();
        }
        // 10. Crea una clase Product y un método que aplique un descuento sobre su
        // precio.
        Product producto1= new Product("Pan",5);
        producto1.showPrice();
        producto1.applyDiscount(5);
        producto1.showPrice();

    }
}

// 1
class Book {

    //Atributos
    String title;
    String author;

    //Constructor
    public Book() {

    }

    //3
    public Book(String name, String author) {
        this.title = name;
        this.author = author;
    }

    //Metodos
    public void showInfo() {
        System.out.println("El nombre del libro es " + title + " escrito por " + author);

    }
}

//2
class Dog {

    String name;

    public Dog() {

    }

    public Dog(String name) {
        this.name = name;
    }

    public void Bark() {
        System.out.println(name + " hace: !Guau Guau¡");
    }

    public String getName() {
        return name;
    }
}

//4
class Car {
    String brand;
    String model;

    public Car(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    public void showData() {
        System.out.println("Coche : " + brand + " " + model);

    }

}

//5
class Student {
    String name;
    double score;

    public Student(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public void chekPassed() {
        if (score >= 60) {
            System.out.println("El estudiante " + name + " Aprobo, Nota: " + score);
        } else {
            System.out.println("El estudiante " + name + " Reprobo , Nota: " + score);
        }
    }
}

//6
class BankAccount {
    private String numberAcount;
    private double balance;

    public BankAccount(String name, double balance) {
        this.numberAcount = name;
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposito realizado :" + amount + " Bs.");
        } else {
            System.out.println("El monto ingresado debe ser positivo");
        }
    }

    public void showBalance() {
        System.out.println("Saldo de la cuenta " + numberAcount + " es: Bs." + balance);
    }
}

//7
class rectangle {
    double width;
    double height;


    public rectangle(double width, double height) {

        this.width = width;
        this.height = height;

    }

    public void showCalculations() {
        System.out.println("Rectángulo de " + width + " x " + height);
        System.out.println("Área: " + calculateArea());
        System.out.println("Perímetro: " + calculatePerimeter());
    }

    private double calculateArea() {
        return width * height;
    }

    private double calculatePerimeter() {

        return 2 * (width + height);
    }
}

class worker {
    private String name;
    private double salary;

    public worker(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public void showSalary() {
        System.out.println("Trabajador " + name + " salario " + salary + " Bs.");
    }
}

class people {
    String name;
    int age;

    //Constructor

    public people(String name, int age) {
        this.name = name;
        this.age = age;
    }

    //Metodos
    public void sayHellow() {

        System.out.println("Hola, soy " + name + " y tengo " + age + " años");
    }
}

class Product {
    private String product;
    private double price;

    public Product(String product, double price) {
        this.product = product;
        this.price = price;
    }

    public void applyDiscount(double discountPercentage) {
        if (discountPercentage >= 0 && discountPercentage <= 100) {
            double discountAmount = price * (discountPercentage / 100);
            price -= discountAmount;
            System.out.println("Descuento del " + discountPercentage + "% aplicado");
        } else {
            System.out.println("El descuento debe estar entre 0 y 100%");
        }
    }

    public void showPrice() {
        System.out.println("Producto: " + product + ", Precio: €" + String.format("%.2f", price));
    }
}
