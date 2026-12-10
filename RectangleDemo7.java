public class RectangleDemo7 {
    public static void main(String[] args) {
        Rectangle myRect1 = new Rectangle(10, 20, 15);
        Rectangle myRect2 = new Rectangle(3, 6, 9);
        System.out.println("Volume of first rectangle is: " + myRect1.volume());
        System.out.println("Volume of second rectangle is: " + myRect2.volume());
    }
}