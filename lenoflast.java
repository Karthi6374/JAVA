package Array;

public class lenoflast {
    static void main(String[] args) {
        String [] words={"The","word","is","nothing"};

        if(words.length>0) {
            String lastword = words[words.length - 1];
            int length = lastword.length();

            System.out.println("the word is:" + lastword);
            System.out.println("the length of last word is:" + length);

        }
        else{
            System.out.println("the array is empty");
        }
    }
}
