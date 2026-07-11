package OopsJava.ClassAndObject;

public class Garden {

    // have name and identity
    String name ;

    // have flowers , plants and trees
    Flowers flowers ;

    Trees trees ;

    Plants plants ;

    // can have address
    String address ;

    // can be clean and cutting

    void cutting(){
        System.out.println("plants and trees and be cut to maintain !!");
    }

    void clean(){
        System.out.println("garden can cut ");
    }

    void setName(String name){
        this.name = name ;
    }

    String getName(){
        return this.name ;
    }

    void setFlowers(Flowers flowers){
        this.flowers = flowers;
    }

    Flowers getFlowers(){
        return this.flowers ;
    }

    void setTrees(Trees trees){
        this.trees = trees;
    }

    Trees getTrees(){
        return this.trees;
    }

    void setPlants(Plants plants){
        this.plants = plants ;
    }

    Plants getPlants(){
        return this.plants ;
    }

}
