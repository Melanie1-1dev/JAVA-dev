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

        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(65);
        marks.add(80);
        marks.add(45);
        marks.add(90);
        marks.add(75);
        System.out.println("The marks entered are:");
        for (Integer mark:marks){
            System.out.println(mark);

        }
        marks.set(2,70);
        marks.remove(Integer.valueOf(45));
        System.out.println("The updated marks: ");
        for (Integer mark:marks){
            System.out.println("The marks given: " + mark);
        }
        System.out.println("Totalmarks: " + marks.size());

        ArrayList<String> shoppingList = new ArrayList<>();
        shoppingList.add("Milk");
        shoppingList.add("Rice");
        shoppingList.add("Bread");
        shoppingList.add("Eggs");
        shoppingList.add("Milk");
        shoppingList.add("Sugar");

        System.out.println("The shoppingList is: " + shoppingList);
        System.out.println("Does it contain milk?: " + shoppingList.contains("Milk"));
        shoppingList.remove("Bread");
        System.out.println("The updated shoppinglist: " + shoppingList);

    }
}
