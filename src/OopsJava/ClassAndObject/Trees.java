package OopsJava.ClassAndObject;

public class Trees {

    String name ;

    int number ;

    void watering(){
        System.out.println("watering the tree !");
    }

    void setName(String name){
        this.name = name ;
    }

    void grow(){
        System.out.println("Tree grows ");
    }

    String getName(){
        return this.name ;
    }

    void setNumber(int number){
        this.number = number;
    }
    int getNumber(){
        return this.number;
    }
}
