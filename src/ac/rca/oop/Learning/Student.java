package ac.rca.oop.Learning;

public class Student {
    String name;
    int age;

    void study(){
        System.out.println(name + "is studying");
        class Main{
            public static void main(String[] args){
                Student S1 = new Student();
                S1.name = "Alice";
                S1.age = 19;

                Student S2 = new Student();

                S2.name = "Melanie";
                S2.age = 23;

                S1.study();
                S2.study();
            }
        }
    }
}
