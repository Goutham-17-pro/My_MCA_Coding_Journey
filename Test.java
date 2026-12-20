
public class Test
 {
   int a,b;

     Test(int i,int j  ) {

        a=i;
        b=j;
    }
    boolean equal(Test o) 
    {
        if (o.a==a&&o.b==b) return true;
            else 
                return  false;
       
    }
}

class passob
{
    public static void main(String[] args) {
        
        Test    obj1 = new  Test(100,22);

          
        Test    obj2 = new  Test(100,22);

          
        Test    obj3 = new  Test(-1,-1);

        System.out.println("obj1==obj2: "+obj1.equal(obj2));
        System.out.println("obj1==obj3: "+obj1.equal(obj3));
        System.out.println("obj2==obj3: "+obj2.equal(obj3));


    }
}