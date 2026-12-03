package ac.rca.oop.Learning;

public class Student {
    String name;
    int age;

    void displayPerson(){
        System.out.println(name);
        System.out.println(age);
    }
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

    static class Studen{
        private int age;

        public void setAge(int age){
            if (age >0){
                this.age = age;
            }
        }
        public int getAge(){
            return age;
        }
    }
    static class Learner extends Student{
        String school;

        void displayLearner(){
            System.out.println(school);
        }
    }
        public static void main(String[] args) {

        Studen studen = new Studen();

        studen.setAge(13);
            System.out.println(studen.getAge());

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

            Student student = new Student();
            student.name = "Melanie n";
            student.age = 18;
            Learner learner = new Learner();
            learner.school = "RCA";

            student.displayPerson();
            learner.displayLearner();

        }
    }
