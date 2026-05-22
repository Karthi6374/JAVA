package task;

import java.util.Scanner;

public class password {
    static void main(String[] args) {

        Scanner sc1=new Scanner(System.in);
        System.out.println("enter username");
        String u= sc1.next();

        System.out.println("enter password");
        int p= sc1.nextInt();

        int p1=123;
        String u1= "karthi";

        if(u.equals(u1) && p==p1){

            System.out.println("validate");

        }
        else if (!u.equals(u1)) {

            System.out.println("wrong username");

            if (p!=p1){

                System.out.println("wrong password");

            }



        }

        else if (p!=p1) {

            System.out.println("wrong password");

        }
        else
            System.out.println("incorrect");

    }
}
