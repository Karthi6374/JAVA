package ExceptionHandling;

import java.util.InputMismatchException;
class InvalidPasswordException extends Exception {
    public InvalidPasswordException(String message) {
        super(message);
    }
}

public class ValidPassword {
    static void ValidPasword(String pwd) throws InvalidPasswordException{
        if(pwd.length()<8){

            throw new InvalidPasswordException("invalid password");
        }else{
            System.out.println("valid");
        }

    }

    public static void main(String[] args) {
        try{
            ValidPassword.ValidPasword("abn+294");
        }
        catch (InvalidPasswordException ex){
            System.out.println("exception caught: "+ex.getMessage());
        }

    }
}
