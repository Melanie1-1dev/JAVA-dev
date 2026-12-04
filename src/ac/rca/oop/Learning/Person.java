package ac.rca.oop.Learning;

import org.apache.logging.log4j.core.StringLayout;

public class Person {
    public String Firstname;
    public String Lastname;
    public int age;

    public Person() {
    }

    public Person(String Firstname, String Lastname, int age) {
        this.Firstname = Firstname;
        this.Lastname = Lastname;
        this.age = age;

    }

    public void hello() {
        System.out.println("hello world");
    }

    public String toString() {
        return Firstname + " " + Lastname
                + " is " + age + "years old";
    }


    static class Students extends Person {
        private String school;
        private String grade;
        private String stream;

        public Students(String Firstname, String Lastname, int age, String school,
                        String grade, String stream) {
            super(Firstname, Lastname, age);
            this.school = school;
            this.grade = grade;
            this.stream = stream;
        }

        @Override
        public String toString() {
            return super.toString()
                    + ", School: " + school
                    + ", Grade: " + grade
                    + ", stream: " + stream;
        }
    }


    static class subClass extends Person {
        @Override
        public void hello() {
            System.out.println("hello rca");

        }

    }

    static class Employee extends Person {
        private String institution;
        private String position;

        public Employee(String Firtname, String Lastname, int age, String institution, String position) {
            super(Firtname, Lastname, age);

            this.institution = institution;
            this.position = position;

        }

        @Override
        public String toString() {

            return super.toString()
                    + ", Institution: " + institution
                    + ", position: " + position;
        }
    }


    public static void main(String[] args) {
        Person.Students students = new Person.Students("Alice", "Mugisha",
                18, "RCA", "S5", "S5 A");
        Employee employee = new Employee("John", "Peter", 30, "RCA", "Teacher");
        System.out.println(students);
        System.out.println(employee);
    }
}