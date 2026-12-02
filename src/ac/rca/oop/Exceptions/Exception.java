package ac.rca.oop.Exceptions;

public class Exception {


    public void main(String[] args) {
        int num1 = 20;
        int num2 = 0;


        try {
            int result = num1 / num2;
            System.out.println("The result: " + result);

        } catch (ArithmeticException e) {
            System.out.println("Can't divide by zero");
        }
        System.out.println("The final");

        int[] myArray = {10, 20, 30, 40, 50};

        try{
            System.out.println(myArray[5]);
        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array index");
        }

        System.out.println("Program finished");

        String text = "Hello";

        try{
            int number = Integer.parseInt(text);
            System.out.println(number);
        }

        catch (NumberFormatException e){
            System.out.println("The string is not a valid number");
        }

        int marks = 80;
        int total = 0;

        try{
            int result = marks/total;
            System.out.println(result);
        }
        catch (ArithmeticException e){
            System.out.println("Cannot divide by zero");
        }
        finally {
            System.out.println("Marks calculation completed");
        }

        int[] numbers = {5, 10, 15};
        String texts = "abc";

        try{
            System.out.println(numbers[6]);

        }
        catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Array index error");

        }
        try{
            int number = Integer.parseInt(texts);
            System.out.println(number);
        }
        catch (NumberFormatException e){
            System.out.println("Number format error");
        }

        try{
            System.out.println("Starting the program");
            int result = 10 / 0;
        }
        catch (ArithmeticException e){
            System.out.println("Error caught");
        }
        finally {
            System.out.println("Program ending");
        }
        System.out.println("Outside exception handling");

        int age = 15;

        try{
            if (age < 18){
                throw new IllegalArgumentException();

            }
            System.out.println("You are eligible");

        }
        catch (IllegalArgumentException e){
            System.out.println("You are not eligible");
        }



    }
}
