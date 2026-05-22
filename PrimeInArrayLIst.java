package task;

import java.util.ArrayList;

public class PrimeInArrayLIst {
    static boolean isprime(int num){
        if(num<=1)return false;

        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(17);
        list.add(19);
        list.add(23);
        list.add(36);

        int maxprime=-1;

        for(int num:list){
            if(isprime(num)&&num>maxprime){

                    maxprime=num;

            }
        }
        if(maxprime==-1){
            System.out.println("No prime number found");
        }
        else{
            System.out.println("prime num is:"+maxprime);
        }

    }
}


