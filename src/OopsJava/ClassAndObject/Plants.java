package OopsJava.ClassAndObject;

public class Plants {

    int number ;

    String name ;

    void planting(){
        System.out.println("Planting the plants !");
    }

    void watering(){
        System.out.println("watering the plants !");
    }

    void cutting(){
        System.out.println("cutting the plants !");
    }

    void setNumber(int number){
        this.number = number ;
    }

    int getNumber(){
        return this.number;
    }

    void setName(String name){
        this.name = name ;
    }

    String getName(){
        return this.name;
    }
}
