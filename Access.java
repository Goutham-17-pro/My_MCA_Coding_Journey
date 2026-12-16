public class Access {

    int a;
    public int b;
    private int c;
    void setc(int i)
    {
        c=i;
    }
    int getc()
    {
        return c;
    }
    
}

class AccessDemo
{
    public static void main(String args[])
    {
        Access ob = new Access();

        ob.a=10;
        ob.b=20;
        ob.setc(100);
        System.out.println("a, b and c :"+ob.a+" "+ob.b+" "+ob.getc());
    }
}
class useStatic
{
    static int a=3;
    static int b;

    static void callme(int x)
    {
        System.out.println("a: "+a);
        System.out.println("b: "+b);
        System.out.println("x: "+x);
    }
    static
    {
        System.out.println("Static block initialized.");
        b=a*4;
    }
   
    public static void main(String args[])
    {
        callme(42);
    }
}