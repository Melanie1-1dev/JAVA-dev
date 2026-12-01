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

    }
}
