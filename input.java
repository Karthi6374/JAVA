package training;

import java.util.Scanner;

public class input {

    static void main(String[] args) {

        double pi=3.14;
        Scanner scanner=new Scanner(System.in);

        System.out.println("enter radius: ");

        int r=scanner.nextInt();

        double area=pi*r*r;

        System.out.println(area);

        System.out.println("enter age");
        int age1=scanner.nextInt();


        scanner.nextLine();//after getting int input (safely mention one empty scanner) becz it will take enter as string value


        if (age1>18){
            System.out.println("e for vote");
        }else{
            System.out.println("not e for vote");
        }


        System.out.println("enter name");
        String name=scanner.nextLine();
        System.out.println(name);



    }
}
