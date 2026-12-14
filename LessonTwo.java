import java.util.Locale;
import java.util.Scanner;
import java.util.UUID;

public class LessonTwo {
    static void main() {
//printHello();
//System.out.println (median(1, 2, 3 ));

        String name = "Jone";
        String surname = "Jones";
        String surname2 = "JoneS";
        surname.toUpperCase();
        surname = surname.toUpperCase(); //Makes it uppercase
// System.out.println(surname);
        //String fullName = name + " " + surname;  // The full name is now a single string
        //System.out.println(surname.equals(surname2));
        // System.out.println(surname.equalsIgnoreCase(surname2));
        //System.out.println(surname.length());


    }

    static void printHello() {
        System.out.println("Hello");
        System.out.println("World Again");
        System.out.println("Hello World");

    }

    static double median(int a, int b, int c) {
        double sum = 0;
        return (a + b + c) / 2;


    }

    static void main(String[] args) {

        char[][] array = new char[5][5];
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = (char) ('a' + i);
            }

        }
        printMatrix(array);

    }


    static void printMatrix(char[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");

            }
        }

    }

    public class BankAccount {
        private double balance;

        public double getBalance() {
            return balance;
        }

        public void deposit(double amount) {
            if (amount > 0) {
                balance += amount;
            }

        }

        interface PaymentMethod {
            void pay(double amount);
        }

        abstract class BasePayment implements PaymentMethod {
            protected String currency = "AMD";

            protected void logPayment(double amount) {
                System.out.println("Վճարում՝ " + amount + " " + currency);
            }
        }

        class CardPayment extends BasePayment {
            @Override
            public void pay(double amount) {
                logPayment(amount);
                // Այստեղ կարող է լինել բանկային շլյուզի ներքին տրամաբանությունը
            }
        }
    }

    static class Animal { // Parent class
        public void makeSound() {
            System.out.println("Կենդանին ձայն է հանում");
        }
    }

    static class Dog extends Animal { // Child class
        @Override
        public void makeSound() {
            System.out.println("Հաչում է՝ Հա՛ֆ-հա՛ֆ");
        }
    }

    static class Cat extends Animal { // Child class
        @Override
        public void makeSound() {
            System.out.println("Մլավում է՝ Մյա՛ու");
        }
    }

   class Main {
        public static void main(String[] args) {
            Animal a1 = new Dog();
            Animal a2 = new Cat();

            a1.makeSound(); // Տպում է՝ Հաչում է՝ Հա՛ֆ-հա՛ֆ
            a2.makeSound(); // Տպում է՝ Մլավում է՝ Մյա՛ու
        }
    }
}
class Vehicle {
    String brand = "Toyota";

    void start() {
        System.out.println("Շարժիչը միացված է");
    }
}

class Car extends Vehicle {
    int doors = 4;

    void honk() {
        System.out.println("Բի՛-բի՛պ");
    }
}

class main {
    public static void main(String[] args) {
        Car myCar = new Car();
        System.out.println(myCar.brand); // Ժառանգված է Vehicle-ից -> Toyota
        myCar.start();                   // Ժառանգված է Vehicle-ից
        myCar.honk();                    // Car-ի սեփական մեթոդը
    }
}

class Notification {
    public void send(String message) {
        System.out.println("Ընդհանուր ծանուցում․ " + message);
    }
}

class EmailNotification extends Notification {
    @Override
    public void send(String message) {
        System.out.println("Ուղարկվում է Email․ " + message);
    }
}

 class NotificationDemo {
public static void main(String[] args) {
        Notification n = new EmailNotification();
        n.send("Հաշիվը թարմացվել է"); // Կանչվում է EmailNotification-ի տարբերակը
    }
}

abstract class Shape {
    String color;

    Shape(String color) {
        this.color = color;
    }

    abstract double getArea(); // Պարտադիր իրականացվում է ժառանգում

    void printColor() {
        System.out.println("Գույնը՝ " + color);
        interface Playable {
            void play();
        }

        class MusicPlayer implements Playable {
            @Override
            public void play() {
                System.out.println("Նվագարկվում է երաժշտություն");
            }
        }

    }
}
class Example {
    public static void checkAge(int age) throws IllegalArgumentException {
        if (age < 0) {
            throw new IllegalArgumentException("Տարիքը չի կարող լինել բացասական");
        }
    }

    public static void main(String[] args) {
        try {
            checkAge(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Սխալ՝ " + e.getMessage());
        } finally {
            System.out.println("Ստուգումն ավարտվեց");
        }
        String expectedTitle = "Example Domain";
        String actualTitle = "Example Domain";

        assert actualTitle.equals(expectedTitle) : "Էջի վերնագիրը չի համընկնում";

    }
}
//<dependency>
//    <groupId>org.junit.jupiter</groupId>
//    <artifactId>junit-jupiter</artifactId>
//    <version>5.11.0</version>
//    <scope>test</scope>
//</dependency>

