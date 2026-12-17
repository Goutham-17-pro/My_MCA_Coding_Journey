abstract  class Ab {
    abstract void callme();
    void callmetoo()
    {
        System.out.println("thise is a concreate method");
    }
    
}

class B extends Ab
{
    void callme()
    {
        System.out.println("B is a implimention of call me");
    }
}
class AbstractDemo
{
    public static void main(String[] args) {
        B b =new B();
        b.callme();
        b.callmetoo(); 
    }
}
