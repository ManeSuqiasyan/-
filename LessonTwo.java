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
        return(a+b+c)/2;


    }

    static void main (String [] args) {
Scanner keyboard = new Scanner(System.in); //պասիվ ա  հենց ծրագիրը սկսվի ինքը կարդում այն ինչ կատարվում ակլավյատուրայում։
       // System.out.println("Entre a namber; ");
        int a = keyboard.nextInt();
        //System.out.println("num; ");
        System.out.print("Enter the first number: ");
        String number = keyboard.next();
        System.out.println("Enter the second number: ");


     String name = "    Jon e    ";
        //System.out.println(name); // մեջտեղի պրաբելը չի հանում հանում ա միայն վերջինները
   String surname = "Hello Yerevan ";
  // System.out.println(surname.charAt(1));//charAt-ին հարկավոր է տալ արժեք Ծրագրավորման մեջ արժեքները սկվում են 0-ից H-0-ն։
  //System.out.println(name.substring(5));
  //System.out.println(surname.substring(12)); // տալիս էս արժեք տպում է վերջը կամ սկիզբը
  //System.out.println(surname.indexOf("Yerevan")); // վերադարձնում է այն կետը որտեղից կսվում ա այդ բառը

//System.out.println(name.compareTo(surname));//դասավորում է այբենական կարգով

    }



    }


