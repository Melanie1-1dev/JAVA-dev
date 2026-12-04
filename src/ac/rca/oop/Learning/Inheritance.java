package ac.rca.oop.Learning;

public class Inheritance {
    static class Animal{

        void sound(){
            System.out.println("Animal makes a sound");
        }
        void eat(){
            System.out.println("Eating");

        }
    }

    static class Ddog extends Animal{
        @Override
        void sound(){
            System.out.println("Dog barks");
        }

    }

    static class Dog extends Animal{
        void  bark(){
            System.out.println("Barking");
        }
        void sound(){
            super.sound();
            System.out.println("Dog barks now");
        }
    }

    static class BabyDog extends Dog{
        void weep(){
            System.out.println("Weeping");
        }
    }
    static class Cat extends Animal{
        void meow(){
            System.out.println("Meowing");
        }
    }
    static class Person{
        String name;

        Person(String name){
            this.name = name;

        }
    }

   static class Student extends Person {
        int age;

        Student(String name, int age){
            super(name);
            this.age = age;

        }

    }
public static void main(String[] args){
Dog dog = new Dog();
dog.eat();
dog.bark();
dog.sound();

BabyDog babyDog = new BabyDog();
babyDog.weep();

Cat cat = new Cat();
cat.meow();

Student student = new Student("Alice", 18);
    System.out.println("Student: " + student.name + ", Age: " + student.age);

    Ddog d = new Ddog();
    d.sound();

}

}
