package ac.rca.oop.Learning;

public class Student {
    String name;
    int age;

    void study() {
        System.out.println(name + " is studying");
    }

    static class Calculator {
        int add(int a, int b) {
            return a + b;
        }

        int add(int a, int b, int c) {
            return a + b + c;
        }

        double add(double a, double b) {
            return a + b;
        }
    }

    static class Car {

        String color;
        int speed;

        void drive() {
            System.out.println("The car is moving");
        }
    }
        public static void main(String[] args) {
            Student S1 = new Student();

            S1.name = "Alice";
            S1.age = 19;

            Student S2 = new Student();

            S2.name = "Melanie";
            S2.age = 23;

            S1.study();
            S2.study();

            Calculator c = new Calculator();

            System.out.println(c.add(5, 3));
            System.out.println(c.add(5, 3, 2));
            System.out.println(c.add(5.5, 2.5));


        }
    }
