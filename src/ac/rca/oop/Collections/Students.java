package ac.rca.oop.Collections;

import com.google.protobuf.Value;
import org.apache.commons.compress.archivers.ar.ArArchiveEntry;
import org.apache.poi.util.ArrayUtil;

import java.security.Key;
import java.util.*;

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

        HashSet<String> student = new HashSet<>();

        student.add("Alice");
        student.add("Bob");
        student.add("Eric");
        students.add("Alice");
        students.add("Peter");
        students.add("Bob");
        students.add("David");

        System.out.println("Students: ");

        for (String stud : student){
            System.out.println(stud);
        }

        System.out.println("Total unique students: " + student.size());

        System.out.println("Contains Eric: " + student.contains("Eric"));

        System.out.println("Contains Mary: " + student.contains("Mary"));


        HashSet<Integer> numb = new HashSet<>();

        numb.add(10);
        numb.add(20);
        numb.add(30);
        numb.add(40);
        numb.add(10);
        numb.add(20);
        numb.add(20);
        numb.add(50);
        numb.add(30);

        System.out.println("The given numbers are: " + numb);
        System.out.println("The size of the given numbers: " + numb.size());

        numb.remove(Integer.valueOf(40));
        System.out.println("Does the 40 still exists? " + numb.contains(40));
        System.out.println(" Does the 50 still exists? " + numb.contains(50));

        System.out.println("After the updates: ");
        System.out.println("The final output is: " + numb);


      ArrayList<String> names = new ArrayList<>();
      names.add("John");
      names.add("Mary");
      names.add("Peter");
      names.add("John");
      names.add("David");
      names.add("Mary");
      names.add("Eric");
      System.out.println(names);
      HashSet<String> uniqueNames = new HashSet<>();

      uniqueNames.addAll(names);
      System.out.println(" Hashset: " + uniqueNames);
      System.out.println("The size of the arrayList is:" +names.size());
      System.out.println("The size of the Hashset is: " + uniqueNames.size());


      ArrayList<String> classA = new ArrayList<>();
      ArrayList<String> classB = new ArrayList<>();
      ArrayList<String> commonStudents = new ArrayList<>();


      classA.add("Alice");
      classA.add("Bob");
      classA.add("Peter");
      classA.add("David");
      classA.add("Eric");

      classB.add("Peter");
      classB.add("Eric");
      classB.add("Maru");
      classB.add("John");
      classB.add("Alice");


      for (String studen:classA){
        if(classB.contains(studen)){
          commonStudents.add(studen);
          System.out.print("The common students: ");
          for (String stude : commonStudents){
            System.out.println(stude);
          }
          System.out.println("Number of the common students: " + commonStudents.size());
        }
      }

      ArrayList<Integer> results = new ArrayList<>();
      results.add(80);
      results.add(70);
      results.add(80);
      results.add(90);
      results.add(60);
      results.add(70);
      results.add(80);
      results.add(50);
      results.add(90);

      System.out.println("The original marks are: "  + results);
      HashSet<Integer> result = new HashSet<>();
      result.addAll(results);

      System.out.println("The unique marks are: " + result);

      System.out.println("The number of unique marks: " + result.size());

      int highest = 0;
      for (int mark: result){

        if (mark > highest){
          highest = mark;
        }
      }

      System.out.println("Highest mark is: " + highest);

      ArrayList<String> registereStudent = new ArrayList<>();

      registereStudent.add("Melanie");
      registereStudent.add("Ornella");
      registereStudent.add("Nicole");
      registereStudent.add("Alice");
      registereStudent.add("Clever");
      registereStudent.add("Nicole");
      registereStudent.add("Samuel");
      registereStudent.add("Ornella");

      HashSet<String> uniqueName = new HashSet<>();

      uniqueName.addAll(registereStudent);

      System.out.println("The following are all students registered: " + registereStudent);
      System.out.println("The following are the unique students from those registered: " + uniqueName);

      System.out.println("The total number of registration: " + registereStudent.size());
      System.out.println("The total number of unique students: " + uniqueName.size());

      for (String stu:uniqueName){
        System.out.println(stu);
      }

      int totalRegistrations = registereStudent.size();
      int totaluniqueStudents = uniqueName.size();

      int duplicateRegistrations = totalRegistrations-totaluniqueStudents;

      System.out.println("Registration statistics: ");
      System.out.println("Total registartions: " + totalRegistrations);
      System.out.println("Unique students: " + totaluniqueStudents);

      System.out.println("Duplicate registrations: " + duplicateRegistrations);

      HashMap<Integer, String> Learners = new HashMap<>();
      Learners.put(101, "Alice");
      Learners.put(102, "Melanie");
      Learners.put(103, "Ornella");
      Learners.put(104, "Nicole");
      Learners.put(105, "Bebe");
      Learners.put(106, "Twin");

      System.out.println(Learners);

      System.out.println(Learners.get(103));

      System.out.println("Does it exists:(203):  " + Learners.containsKey(203));
      System.out.println("Does he/she exists? (Alice): " + Learners.containsValue("Alice"));

      Learners.remove(105);

      System.out.println("Printing the updated one: " + Learners);

      System.out.println("The size of the students entered: " + Learners.size());

      System.out.println("The other way of accessing the values: ");
      Learners.forEach((key, value) ->{
        System.out.println(key + ":" + value);
      });

HashMap<Integer, String> name = new HashMap<>();
name.put(101, "Alice");
name.put(102, "Melanie");
name.put(103, "Mimi");
name.put(104, "Nickyy");
name.put(105, "Bebe");

      System.out.println(name);
      System.out.println("The total number of students are: " + name.size());

      System.out.println("Does it exists:(103) " + name.containsKey(103));
      System.out.println("The name of the student with ID 104 is: " + name.get(104));


      HashMap<String, String> countries = new HashMap<>();
      countries.put("Rwanda", "Kigali");
      countries.put("Uganda", "Kampala");
      countries.put("Kenya", "Nairobi");
      countries.put("Tanzania", "Dodoma");
      countries.put("Burundi", "Gitega");

      for (Map.Entry<String, String> entry:countries.entrySet()){

        System.out.println(entry.getKey() + ":" + entry.getValue());

      }
      System.out.println("The capital city of Rwanda: " + countries.get("Rwanda"));

      System.out.println("Doess Kenya exists?: " + countries.containsKey("Kenya"));

      System.out.println("Is kenya available as a value: " + countries.containsValue("Kenya"));

      System.out.println("Is Kigali exists as a value: " + countries.containsValue("Kigali"));

      countries.remove("Burundi");

      System.out.println("The updated Hashmap: ");
      for (Map.Entry<String, String> entry : countries.entrySet()){
        System.out.println(entry.getKey() + ":" + entry.getValue());
      }

      ArrayList<Integer> numbers = new ArrayList<>();

      numbers.add(10);
      numbers.add(20);
      numbers.add(30);
      numbers.add(40);
      numbers.add(50);
      numbers.add(60);

      Iterator<Integer> iterator = numbers.iterator();

      while(iterator.hasNext()){
        Integer number = iterator.next();

        System.out.println(number);
      }
      ArrayList<Integer> number = new ArrayList<>();

      number.add(10);
      number.add(20);
      number.add(35);
      number.add(40);
      number.add(15);
      number.add(50);
      number.add(25);

      System.out.println("Original numbers: " + number);

      Iterator<Integer> iterator1 = number.iterator();

      while(iterator1.hasNext()){
        Integer num = iterator1.next();

        if (num > 30){
          iterator1.remove();
        }

      }

      System.out.println("Remaining numbers: " + number);


      HashMap<String, Integer> studMarks = new HashMap<>();
      studMarks.put("Alice", 75);
      studMarks.put("Bob", 35);
      studMarks.put("David", 80);
      studMarks.put("Eric", 45);
      studMarks.put("Peter", 60);
      studMarks.put("Mary", 25);

      System.out.println("All the students before removing anyone: ");
      for (Map.Entry<String, Integer> entry:studMarks.entrySet()){

        System.out.println(entry.getKey() + ":" + entry.getValue());

      }

      Iterator<Map.Entry<String, Integer>> iterator2 = studMarks.entrySet().iterator();

      while(iterator2.hasNext()){
        Map.Entry<String, Integer> entry = iterator2.next();

        Integer mark = entry.getValue();

        if(mark < 50 ){
          iterator2.remove();

        }

        System.out.println("\n Students who passed: ");
        for (Map.Entry<String, Integer> entryy : studMarks.entrySet()){
          System.out.println(entry.getKey() + ":" + entryy.getValue());
        }

        System.out.println("Number of stu7dents who passed: " + studMarks.size());

      }

    }
}
