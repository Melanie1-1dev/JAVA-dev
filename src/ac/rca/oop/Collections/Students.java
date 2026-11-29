package ac.rca.oop.Collections;

import java.util.ArrayList;

public class Students {
    public static void main(String[] args) {


        ArrayList<String> students = new ArrayList<>();
        students.add("Alice");
        students.add("Bob");
        students.add("David");
        students.add("Eric");
        students.add("Peter");

      for (String student:students){
          System.out.println(student);
      }
        System.out.println("Total students: " + students.size());
      students.add("Mary");
        System.out.println("Updated students:");
        for (String student:students){
            System.out.println(student);
        }
    }
}
