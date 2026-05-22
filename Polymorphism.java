package training;

public class Polymorphism {
    static void main(String[] args) {
        Addition add=new Addition();
        add.sum(10,10);
        add.sum(10,10,10);
        add.sum(10.5,6.5);
        add.sum();
    }
}

class Addition{
    void sum(int a,int b){
        System.out.println(a+b);
    }

    void sum(int a,int b,int c){
        System.out.println(a+b+c);
    }

    void sum(double a,double b){
        System.out.println(a+b);
    }
    void sum(){
        System.out.println("Hello");
    }
}
