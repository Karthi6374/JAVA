package training;

public class Oops {
    static  int a1=100;
    static int b1=200;
    static void main(String[] args) {
//        Student obj1=new Student(1,"Jack","Flutter");
//        obj1.display();
//
//        Student obj2=new Student(2,"Radha","Java");
//        obj2.display();

        Student obj1=new Student();
        obj1.id=1;
        obj1.name="Sara";
        obj1.course="Java";
        obj1.display();

        Student obj2=new Student();
        obj2.id=2;
        obj2.name="John";
        obj2.course="React";
        obj2.display();
        A obj3=new A();
        obj3.f1();


    }

}

class Student{
    int id;
    String name;
    String course;

//constructor
//    Student(int id1,String name1,String course1){
//      this.id=id1;
//      this.name=name1;
//      this.course=course1;
//    }

    //non  param
//    Student(){
//
//    }
    void display(){
        System.out.println(id);
        System.out.println(name);
        System.out.println(course);
    }
}

class A{
    void f1(){
        System.out.println("Method of class A");
    }
}
