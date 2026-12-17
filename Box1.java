public class Box1 {
    double width,height,depth;

    Box1(double w,double h,double d){
        width=w;
        height=h;
        depth=d;
    }

    Box1(){
        width=height=depth=-1;
    }

    Box1(double len){
        width=height=depth=len;
    }

    double volume(){
        return width*height*depth;
    }
    
}

class OverloadDemo{
    public static void main(String[] args) {


     Box1 mybox1=new Box1(10,20,15);
     Box1 mybox2=new Box1();
     Box1 mycube=new Box1(7);


     double vol =mybox1.volume();
     System.out.println("Volume of mybox1 is "+vol);

     vol=mybox2.volume();
     System.out.println("Volume of mybox2 is "+vol);

     vol=mycube.volume();
     System.out.println("Volume of mycube is "+vol);    
    
    }

}
