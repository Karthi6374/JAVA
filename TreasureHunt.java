package task;
import java.util.*;
public class TreasureHunt   {
 public static String reverseWords(String Sentence) {
     String[] words = Sentence.split(" ");
     StringBuilder reversed = new StringBuilder();

     for (int i = words.length - 1; i >= 0; i--) {
         reversed.append(words[i]).append(" ");

     }
     return reversed.toString().trim();
 }
     public static  int countvowels(String str){
         int count=0;
         String vowels="aeiouAEIOU";

         for(char ch:str.toCharArray()){
             if(vowels.indexOf(ch)!=-1)    {
                 count++;
             }
         }
return count;

 }
    public static int square(int num) {
        return num * num;
    }
    public static char findCharacter(int num) {
        String secretWord = "Process";
        String referenceWord = "Algorithm";

        int N = num % referenceWord.length();

        return secretWord.charAt(N);
    }

    public static void main(String[] args) {

        String sentence = "Code challenges ignite minds";


        String reversed = reverseWords(sentence);
        System.out.println("Reversed Sentence: " + reversed);

        int vowelCount = countvowels(reversed);
        System.out.println("Vowel Count: " + vowelCount);

        int squared = square(vowelCount);
        System.out.println("Squared Value: " + squared);


        char letter = findCharacter(squared);
        System.out.println("Selected Letter: " + letter);


        System.out.println("Secret Word: BUG");
    }
}


