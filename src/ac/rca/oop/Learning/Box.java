package ac.rca.oop.Learning;

public class Box {
    public double length;
    public double height;
    public double width;
    public double volume;

    public Box(){};
    public Box(double length, double width, double height){
        this.length = length;
        this.height = height;
        this.width = width;

    }

    public double volume(){
        return length * width * height;

    }

    public void printMe(){
        System.out.println("Length: " + length);
        System.out.println("Width: " + width);
        System.out.println("Height: " + height);
        System.out.println("Volume: " + volume());

    }
    @Override
    public String toString(){
        return "Box [length=" + length
                + ", width=" + width
                + ", height=" + height
                + ", volume=" + volume() + "]";
    }

    static class BoxWeight extends Box {
        private double weight;

        public BoxWeight(double length, double width, double height, double weight) {
            super(length, width, height);
            this.weight = weight;

        }

        @Override
        public void printMe() {
            super.printMe();

            System.out.println("Weight: " + weight);
        }

        @Override
        public String toString() {

            return super.toString()
                    + ", Weight: " + weight;
        }

        static class BoxShipping extends BoxWeight {
            private double cost;
            private String address;

            public BoxShipping(double length, double width, double height, double weight, double cost, String address) {
                super(length, width, height, weight);

                this.cost = cost;
                this.address = address;
            }

            @Override
            public void printMe() {
                super.printMe();
                System.out.println("Address: " + address);
                System.out.println("Shipping cost: " + cost);
            }

            @Override
            public String toString() {

                return super.toString()
                        + ", Cost: " + cost
                        + ", Address: " + address;

            }
        }
    }

            public static void main(String[] args){
                Box b = new Box(10, 5, 4);
                BoxWeight bw = new BoxWeight(10, 5, 4, 20);
                BoxWeight.BoxShipping bs = new BoxWeight.BoxShipping(
                        10, 5, 4, 20, 500, "Kigali"
                );
                System.out.println("BOX");
                b.printMe();
                System.out.println("\nBOX WEIGHT");
                bw.printMe();
                System.out.println("\nBOX SHIPPING");
                bs.printMe();
                System.out.println("\nUsing to String()");
                System.out.println(b);
                System.out.println(bw);
                System.out.println(bs);

            }
        }

