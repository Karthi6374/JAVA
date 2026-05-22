package training;

import java.util.Scanner;

public class optr {
    static void main(String[] args) {
        int num1=10;
        int num2=3;

        int sum;
        double div;

        sum=num1+num2;
        div=num1/num2;


        System.out.println("sum "+ sum);
        System.out.println("division : "+ 59/3 );

        System.out.println(10%3);

        System.out.println("division : "+ (double) 59/3);

        double a=10.0;
        double b=3.0;
        System.out.println("double div"+a/b);

        System.out.println("division : "+ (double)10/2);


        System.out.println("relational operator");

        System.out.println(a>b);
        System.out.println(a>=10);

        System.out.println(a==10);//true

        System.out.println(a!=11);//true


        //area of circle

        float pi=3.14f;
        int r=10;
        double area=pi*r*r;
        System.out.println(area);


        //LOGICAL OPERATOR (AND- && OR-|| NOT->!)

        //not operator ->!
        boolean isVerified=true;
        System.out.println(!isVerified);

        System.out.println(!(18>19));

//        String username="admin";
//        String password="admin123";
//
//        Scanner scanner=new Scanner(System.in);
//        System.out.println("enter username: ");
//        String uname=scanner.nextLine();
//
//        System.out.println("enter password: ");
//        String upass=scanner.nextLine();
//
//
//        if (username.equals(uname) || password.equals(upass)){
//            System.out.println("login successfull");
//        }else{
//            System.out.println("invalid credentials");
//        }


//assignment operator += -= *= /= %=  ++ --

        int cart=0;

        System.out.println("cart"+ cart);
        cart+=5; //cart=cart+5;
        System.out.println(cart);


     int counter=10;
        System.out.println(counter);

        System.out.println(counter++); //counter=counter+1 it will pass the value from the memory then will only it will increment

        System.out.println(counter);

        //counter-- counter=counter-1


        int initial=5;
        System.out.println(initial);
        System.out.println(++initial);

    }
}



//1. Arithmetic operators (+ - / * %(modulo-remainder))

//2. Relational operator or comparison operators ==(equals), > >=  < <= !=


//==(if it is number means it will evaluate) => string buffer it will take reference

//3.logical operator(and && or || not !)

//4.assignment operator += -= *= /= %= ++ --(preincrement/predecrement)  valuee--(post increment/post decrement)

//5.ternary operator
