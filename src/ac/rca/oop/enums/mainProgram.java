package ac.rca.oop.enums;

public class mainProgram {

    public static void main (String [] args){
        Gender gender=Gender.MALE;
        System.out.println(gender);
        String male= gender.name();
        int index= gender.ordinal();
        System.out.println(male + " on index " + index);
    }
}