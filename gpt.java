package functions;

import java.util.Scanner;

public class gpt {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number:");
        int num = sc.nextInt();

        String result = checkEvenOrOdd(num);
        System.out.println("the num is:" + result);

    }
       static String checkEvenOrOdd(int num){


            return (num % 2 == 0) ? "even" : "odd";
        }
}
