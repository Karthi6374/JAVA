package Oops;

public class Object {
    static void main(String[] args) {
        car obj = new car(" suzuki");
        year obj1=new year(2002);
        obj.display();
        obj1.display();
    }
}
        class car {
            String model;

            car(String brand) {
                this.model = brand;
            }

            void display() {
                System.out.println("brand is:" + model);


            }
        }
        class year{
    Integer yr;
    year(Integer year){
        this.yr=year;
    }
    void display(){
        System.out.println("year is: "+yr);
    }

        }



