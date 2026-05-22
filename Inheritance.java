package training;

public class Inheritance {
    static void main(String[] args) {
     //  Rectangle obj1=new Rectangle(10);   //initiallly we created object for parent
       // Area obj1=new Area(10,5);
       Volume obj1=new Volume(10,5,3);
//       obj1.displayLen();
//       obj1.displayArea();
//       obj1.displayVolume();
        obj1.display();

    }
}

class Rectangle{
    int len;

    Rectangle(int length){
        this.len=length;
    }

    void display(){
        System.out.println("Length is "+len);
    }

}

class Area extends Rectangle{
    int breadth;

    Area(int len,int bre){
        super(len);
      this.breadth=bre;
    }

    @Override
    void display(){
        super.display();
        System.out.println("breadth  is "+breadth);
        System.out.println("Area is "+(len*breadth));
    }
}

class Volume extends Area{
    int height;
    Volume(int len,int breadth,int height){
        super(len,breadth);

        this.height=height;
    }
    @Override
    void display(){
        super.display();
        System.out.println("Height is "+height);
        System.out.println("Volume is "+(len*breadth*height));
    }
}

