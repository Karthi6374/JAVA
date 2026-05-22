package training;

public class nestedfor {

    static void main(String[] args) {


        for(int i=1; i<=5;i++ ){
            System.out.println("---------------"+i+"----------------------");

            for(int j=0; j<=3; j++){
                System.out.println(i+"X"+j+"="+(i*j));
            }

        }

    }
}


//find the list of prime numbers