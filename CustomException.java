package training;

public class CustomException {
    static void main(String[] args) {
        try{
           checkEligibility(10);

        }
        catch(AgeInvalidException ex){
            System.out.println(ex);
        }

    }

    static void checkEligibility(int age) throws AgeInvalidException {
        if(age>=18){
            System.out.println("Eligible for vote");
        }
        else{
            throw new AgeInvalidException("Not eligible for vote");
        }
    }


}

class AgeInvalidException extends Exception{
    AgeInvalidException(String message){
        super(message);
    }
}
