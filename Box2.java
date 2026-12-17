public class Box2 {
    double width,height,depth;

    Box2(Box2 ob){
        width=ob.width;
        height=ob.height;
        depth=ob.depth;
    }

    Box2(double w,double h,double d){
        width=w;
        height=h;
        depth=d;
    }

    Box2(){
        width=height=depth=-1;
    }

    Box2(double len){
        width=height=depth=len;
    }

    double volume(){
        return width*height*depth;
    }
    
}

class OverloadDemo2{
    public static void main(String[] args) {

        Box2 mybox1=new Box2(10,20,15);
        Box2 mybox2=new Box2();
        Box2 mycube=new Box2(7);
        Box2 myclone=new Box2(mybox1);
    
        double vol =mybox1.volume();
        System.out.println("Volume of mybox1 is "+vol);
    
        vol=mybox2.volume();
        System.out.println("Volume of mybox2 is "+vol);
    
        vol=mycube.volume();
        System.out.println("Volume of mycube is "+vol);    
    
        vol=myclone.volume();
        System.out.println("Volume of myclone is "+vol);



    }
}
