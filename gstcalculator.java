package task;

public class gstcalculator {
    public static void main(String[] args) {
        int rent=4000;
        int night=3;
        int gstrate;

        if( rent<=0 && rent<=1000){
           gstrate=0;

        } else if (rent<=1001 && rent<=7500) {
            gstrate=12;
        }
        else{
            gstrate=18;

        }
        int totalroomcharge=rent*night;
        int gstamount=totalroomcharge*gstrate/100;
        int totalamount=totalroomcharge+gstamount;

        System.out.println("ROOM CHARGE:"+totalroomcharge);
        System.out.println("GST:"+gstamount);
        System.out.println("TOTAL:"+totalamount);

    }
}
