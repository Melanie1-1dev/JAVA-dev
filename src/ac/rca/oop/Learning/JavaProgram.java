package ac.rca.oop.Learning;

interface RadioTelevision{

    void watchTelevision();
    void playRadio();

}

interface AirConditioner{
    void manageTemperature();
}

class SeatNumberException extends Exception{
    SeatNumberException(String message){
        super(message);
    }
}
class Car implements RadioTelevision{

    String color;
    int numberOfSeats;
    int minimumHeight;
    int maximumHeight;

    Car(String color, int numberOfSeats, int minimumHeight, int maximumHeight)
        throws SeatNumberException {

        if (numberOfSeats > 100) {
            throw new SeatNumberException(" The number of seats are beyond the capture");
        }

        this.color = color;
        this.numberOfSeats = numberOfSeats;
        this.minimumHeight = minimumHeight;
        this.maximumHeight = maximumHeight;
    }
            public void watchTelevision(){
                System.out.println("Watching television");

            }
            public void playRadio(){
                System.out.println("Playing radio");
            }

        }
class Toyota extends Car{
    Toyota(String color, int numberOfSeats, int minimumHeight, int maximumHeight)
        throws SeatNumberException {
        super(color, numberOfSeats, minimumHeight, maximumHeight);

    }
}

class Benz extends Car implements  AirConditioner {
    Benz(String color, int numberOfSeats)
            throws SeatNumberException {

        super(color, numberOfSeats, 200, 500);
    }

    public void manageTemperature() {
        System.out.println("Managing temperature");
    }
}
public class JavaProgram {
    public static void main(String[] args) {
        try {
            Toyota toyota = new Toyota("White", 5, 150, 180);
            Benz benz = new Benz("Black", 5);

            toyota.watchTelevision();
            toyota.playRadio();

            benz.watchTelevision();
            benz.playRadio();
            benz.manageTemperature();

        } catch (SeatNumberException e) {
            System.out.println("The number of seats is beyond 100.");
        }
    }
}
