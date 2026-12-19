//Multi level Hirachi 
class Box{
    private double width;
    private double height;
    private double depth;

    // Copy constructor
    Box(Box ob) {
        width = ob.width;
        height = ob.height;
        depth = ob.depth;
    }

    // Parameterized constructor
    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    // Default constructor
    Box() {
        width = height = depth = -1;
    }

    // Cube constructor
    Box(double len) {
        width = height = depth = len;
    }

    // Calculate volume
    double volume() {
        return width * height * depth;
    }
}

// BoxWeight inherits Box
class BoxWeight extends Box {
    double weight;

    // Copy constructor
    BoxWeight(BoxWeight ob) {
        super(ob);
        weight = ob.weight;
    }

    // Parameterized constructor
    BoxWeight(double w, double h, double d, double m) {
        super(w, h, d);
        weight = m;
    }

    // Default constructor
    BoxWeight() {
        super();
        weight = -1;
    }

    // Two-parameter constructor
    BoxWeight(double len, double m) {
        super(len);
        weight = m;
    }
}

// Shipment inherits BoxWeight
class Shipment extends BoxWeight {
    double cost;

    // Copy constructor
    Shipment(Shipment ob) {
        super(ob);
        cost = ob.cost;
    }

    // Parameterized constructor
    Shipment(double w, double h, double d,
             double m, double c) {
        super(w, h, d, m);
        cost = c;
    }

    // Default constructor
    Shipment() {
        super();
        cost = -1;
    }

    // Three-parameter constructor
    Shipment(double len, double m, double c) {
        super(len, m);
        cost = c;
    }
}

// Main class
class DemoShipment {
    public static void main(String args[]) {

        Shipment shipment1 =
            new Shipment(10, 20, 15, 10, 3.4);

        Shipment shipment2 =
            new Shipment(2, 3, 4, 0.76, 1.2);

        double vol;

        // Shipment 1
        vol = shipment1.volume();

        System.out.println("Volume of shipment 1 is " + vol);
        System.out.println("Weight of shipment 1 is " +
                           shipment1.weight);
        System.out.println("Shipping cost: " +
                           shipment1.cost);

        System.out.println();

        // Shipment 2
        vol = shipment2.volume();

        System.out.println("Volume of shipment 2 is " + vol);
        System.out.println("Weight of shipment 2 is " +
                           shipment2.weight);
        System.out.println("Shipping cost: " +
                           shipment2.cost);
    }
}
