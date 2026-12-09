
public class OverLoad {

    public static void main(String args[]) {

        OverLodingDemo ob = new OverLodingDemo();

        int resI;
        double resD;

        ob.trail();
        ob.trail(10);
        ob.trail(10, 20);

        resI = ob.trail(123, true);
        System.out.println("Result of ob.trail(123): " + resI);

        resD = ob.trail(123.25);
        System.out.println("Result of ob.trail(123.25): " + resD);
    }
}