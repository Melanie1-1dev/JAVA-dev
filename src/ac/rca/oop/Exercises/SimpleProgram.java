package ac.rca.oop.Exercises;

public class SimpleProgram {
    public static void main(String[] args){
        int[] myArray = {20,45,76,25,83,11};
        int highest_marks = maximum(myArray);
        System.out.println("The largest among the given marks is:" + highest_marks);
    }
  public static int maximum(int[] array){
        int max = array[0];
        for (int i=0; i < array.length; i++){
            if (array[i] > max){
                max = array[i];
            }
        }
        return max;
  }
}
