package JavaPackage;
public class OOPS_Example {

    // Parent Class (Abstraction + Encapsulation)
    static class Car {
        private int speed; // encapsulation

        public void setSpeed(int s) {
            speed = s;
        }

        public int getSpeed() {
            return speed;
        }

        public void drive() {
            System.out.println("Car is running");
        }
    }

    // Child Class (Inheritance + Polymorphism)
    static class BMW extends Car {
        @Override
        public void drive() { // overriding = polymorphism
            System.out.println("BMW is running fast");
        }
    }

    public static void main(String[] args) {
        Car myCar = new Car();
        myCar.setSpeed(60);
        System.out.println("Car Speed: " + myCar.getSpeed());
        myCar.drive();

        BMW myBMW = new BMW();
        myBMW.setSpeed(120);
        System.out.println("BMW Speed: " + myBMW.getSpeed());
        myBMW.drive();
    }
}

//1. Abstraction
//Car class ek blueprint hai — real car ka idea define karti hai.

//2. Encapsulation
//speed variable private hai → directly change nahi kar sakte, setter/getter use karna hoga.

//3. Inheritance
//BMW extends Car → BMW ne Car ki properties inherit ki.

//4. Polymorphism
//BMW ka drive() override kiya → output change ho gaya.

//5. Runnable
//main() method add kiya → program run ho raha hai.

//6. Static inner classes
//OOPS_Example ke andar class likhi hai to static jaruri tha.


//Java = “Write Once, Run Anywhere” (WORA) language.
//Java ka code JVM (Java Virtual Machine) pe chalta hai.
//Isi wajah se Java platform-independent hai.

//Compiler source code ko convert karta hai: Hello.java  →  Hello.class  (BYTECODE)

//4 Pillars of OOPS
//1.Encapsulation (data + code = one unit)
//2.Inheritance ("extends")
//3.Polymorphism (many forms → Overloading + Overriding)
//4.Abstraction (hide complexity)

//# Java memory do parts hoti hai:
//🔥 Stack Memory
//Local variables
//Method calls

//Fast
//🔥 Heap Memory
//Objects store hote hai
//Slow but large
//Java automatically memory clean karta hai using Garbage Collector.


//Java Data Types
//🔥 Primitive
//int (4 bytes)
//long (8 bytes)
//float (4 bytes)
//double (8 bytes)
//char (2 bytes)
//boolean
//byte
//short

//🔥 Non-primitive
//String
//Arrays
//Class
//Object

//| Package   | Meaning                               |
//| --------- | ------------------------------------- |
//| java.lang | **Most core features**, auto imported |
//| java.util | Collections, Scanner                  |
//| java.io   | File handling                         |
//| java.sql  | JDBC                                  |
//| java.net  | Networking                            |
//| java.time | Date & Time                           |

//Collections = ready-made data structures:
	
//🔥 List
//ArrayList
//LinkedList

//example:-
//ArrayList<String> list = new ArrayList<>();
//list.add("Rohit");
//list.add("Aman");

//🔥 Set
//HashSet
//TreeSet

//🔥 Map
//HashMap
//TreeMap
