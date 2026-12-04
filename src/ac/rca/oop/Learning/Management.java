package ac.rca.oop.Learning;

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
                +
    }
}
public class Management {
}
