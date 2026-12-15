public class Figure {

    double dim1 ;
    double dim2 ;
    Figure(double a, double b) {
        dim1 = a;
        dim2 = b;
    }

    double area() {
        System.out.println("Area for Figure is undefined");
        return 0;
    }
    
}

class Rectangle extends Figure
{
    Rectangle(double a, double b) {
        super(a, b);
    }

    double area() {
        System.out.println("Area for Rectangle is: ");
        return dim1 * dim2;
    }

}

class Training extends Figure
{
    Training(double a, double b) {
        super(a, b);
    }

    double area() {
        System.out.println("Area for Training is: ");
        return dim1 * dim2 / 2;
    }

}

class Overriding 
{
    public static void main(String args[])
    {
        Figure f = new Figure(5, 10);
        Rectangle r = new Rectangle(9, 5);
        Training t = new Training(10, 8);
        Figure figref;
        figref = r;
        System.out.println("Area is " + figref.area());
        figref = t;
        System.out.println("Area is " + figref.area());
        figref = f;
        System.out.println("Area is " + figref.area());
    }
}
