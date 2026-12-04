package ac.rca.oop.Learning;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

class Student implements Comparable<Student>{
    int id;
    String firstName;
    String lastName;
    double grade;
    public Student(int id, String firstName, String lastName, double grade){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.grade = grade;

    }

    @Override
    public int compareTo(Student other){
        int result = Double.compare(this.grade, other.grade);

        if (result == 0){
            result = this.lastName.compareToIgnoreCase(other.lastName);

        }
        if (result == 0){
            result = this.firstName.compareToIgnoreCase(other.firstName);
        }
        return result;
    }
    @Override
    public boolean equals(Object obj){
        if(this == obj){
            return true;
        }

        if (!(obj instanceof Student)){
            return false;
        }
        Student other = (Student) obj;

        return this.id == other.id
                && this.firstName.equals(other.firstName)
                && this.lastName.equals(other.lastName)
                && Double.compare(this.grade, other.grade) == 0;

    }
    @Override
    public int hashCode(){
        return Objects.hash(id, firstName, lastName, grade);
    }
    @Override
    public String toString(){
        return "ID: " + id
                + "First name: " + firstName
                + "Last name: " + lastName
                + "Grade: " + grade;
    }
}
public class Management {
    public static void main(String[] args){
        Set<Student> studentSet = new HashSet<>();
        Student s1 = new Student(101, "Melanie", "Uwimana", 85.5);
        Student s2 = new Student(102, "Mary", "Brown", 75.0);
        Student s3 = new Student(103, "David", "Adams", 90.0);

        studentSet.add(s1);
        studentSet.add(s2);
        studentSet.add(s3);



    }
}
