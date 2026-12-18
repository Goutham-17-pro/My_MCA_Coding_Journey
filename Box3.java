public class Box3 {
    double width,height,depth;

    Box3(Box3 ob){
        width=ob.width;
        height=ob.height;
        depth=ob.depth;
    }

    Box3(double w,double h,double d){
        width=w;
        height=h;
        depth=d;
    }

    Box3(){
        width=height=depth=-1;
    }

    Box3(double len){
        width=height=depth=len;
    }

    double volume(){
        return width*height*depth;
    }
}

class Box2 extends Box3{
    double weight;

    Box2(double w,double h,double d,double m){
        width=w;
        height=h;
        depth=d;
        weight=m;
       
    }

    
    }

class DemoboxWeight{
    public static void main(String[] args) {

        Box2 mybox1=new Box2(10,20,15,34.3);
        Box2 mybox2=new Box2(2,3,4,0.076);
    
        double vol;
    
        vol=mybox1.volume();
        System.out.println("Volume of mybox1 is "+vol);
        System.out.println("Weight of mybox1 is "+mybox1.weight);
    
        System.out.println();
    
        vol=mybox2.volume();
        System.out.println("Volume of mybox2 is "+vol);
        System.out.println("Weight of mybox2 is "+mybox2.weight);
    }
}
