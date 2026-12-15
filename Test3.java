//A Method can return any type of data , include class type data. A method can also return an object of a class type.

public class Test3 {

    int a ;

    Test3(int i) {
        a = i;
    }
    Test3 incrybyten()
    {
        Test3 temp = new Test3(a+10);
        return temp;
    }
}

class retro
{
    public static void main(String args[])
    {
        Test3 ob1 = new Test3(2);
        Test3 ob2 = ob1.incrybyten();
        System.out.println("ob1.a: "+ob1.a);
        System.out.println("ob2.a: "+ob2.a);
        ob2 = ob2.incrybyten();
        System.out.println("ob2.a after second increase: "+ob2.a);
    }
}
