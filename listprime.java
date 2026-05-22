package task;

import java.util.Scanner;

public class listprime {

    public static void main(String[] args)
    {
      Scanner sc=new Scanner(System.in)  ;
        System.out.println("enter a number:");
        int n= sc.nextInt();
        System.out.println("The list of prime"+n+":");

        for(int i=2; i<=n;i++){
        boolean isprime=true;

        for(int j=2;j<=Math.sqrt(i);j++){

            if(i%j==0){
                isprime=false;
                break;
            }
        }

            if(isprime){
                System.out.println(i+"");
            }




        }
    }
}


//sum of digits => int a=12345;  while

//amstrong number  153 => 3^3+5^3+1^3 =27+125+1