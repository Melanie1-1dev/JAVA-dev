package ac.rca.oop.inheritance;

public class SizeBox {
    public static void main(String[] args){
        Size mysize = new Size();
        double volume;
        mysize.length = 20;
        mysize.width = 12;
        mysize.height = 8;

        volume = mysize.length * mysize.height * mysize.width;

        System.out.println("The volume of the given shape: " + volume);

    }
}
