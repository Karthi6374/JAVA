package training;

public class ifelsee {
    static void main(String[] args) {
        int x=19;
        int y=120;

        //condtional statements

        if (x>y){
            System.out.println((double) x/y);
        }

        String coin="tail";

        if (coin=="head"){
            System.out.println("india won the toss");

        }

        if (coin=="head"){
            System.out.println("india won the toss");

        }else{
            System.out.println("pakistan won the toss");
        }


        String signal="Red";

        if(signal.equals("red")){
            System.out.println("stop");
        } else if (signal.equals("green")) {
            System.out.println("go");
        } else if (signal.equals("yellow")) {
            System.out.println("ready");
        }else {

           System.out.println("invalid color");
        }
        int mark=45;
        if(mark>35 && mark<=75){
            System.out.println("average mark");
        }
    }
}
