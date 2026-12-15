//inheritance

public class A {

    int i,j;
    void show()
    {
        System.out.println("i and j are :"+i+" "+j);
    }

}
class B extends A
{
    int k;
    void showk()
    {
        System.out.println("k is :"+k);
    }
    void sum()
    {
        System.out.println("i+j+k :"+(i+j+k));
    }
}

class Simpleinheritance
{
    public static void main(String args[])
    {
        A subob = new A();
        B subob2B = new B();

        subob.i=10;
        subob.j=20;
       System.out.println("Contents of subob :");
        subob.show();
        System.out.println();

        subob.i=7;
        subob.j=8;
        subob2B.k=9;
        System.out.println("Contents of subob :");
        subob.show();
        subob2B.showk();
        System.out.println();
        System.out.println("Sum of i,j and k in subob2B :");
        subob2B.sum();
    }
}
