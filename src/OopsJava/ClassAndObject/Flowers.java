package OopsJava.ClassAndObject;

public class Flowers {

    String name ;

    void planting(){
        System.out.println("Planting the flowers !");
    }
    void watering(){
        System.out.println("watering the plants !");
    }

    void setName(String name){
        this.name = name ;
    }

    String getName(){
        return this.name;
    }
}
