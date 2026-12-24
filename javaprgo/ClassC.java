import package2.ClassB;
class ClassC extends  ClassB{
    int m = 20;
    void displayC()
    {
        System.out.println("class c");
        System.out.println("m =" + m);
        System.out.println("n =" + n);

    }
}

class packaTe2
{
    public static void main(String[] args) {
        
        ClassC obC = new ClassC();
        obC.displayB();
        obC.displayC();
    }
}
