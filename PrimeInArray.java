package task;

public class PrimeInArray {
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
       int arr[]={10,25,17,19,22};
       int maxprime=-1;

       for(int num:arr){
           if(isprime(num)){
               if(num>maxprime){
                   maxprime=num;
               }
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
