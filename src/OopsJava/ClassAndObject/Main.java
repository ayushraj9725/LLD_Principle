package OopsJava.ClassAndObject;

public class Main {

    public static void main(String args[]){

        House house = new House(); // creating object of house class specifying tripathi house really exist somewhere

        house.setName("Tripathi Bangala");
        house.setNumber(1);
        house.setStreetAddress("Mirzapur !");

        // getting house details

        System.out.println("House Name : "+house.getName() +" or "+house.houseName);
        System.out.println("House number : "+house.getNumber());
        System.out.println("House street address : "+house.getStreetAddress());
        System.out.println("*********************************************");

        Trees trees = new Trees();
        trees.setName("Mango Tree");

        Plants plants = new Plants();
        plants.setName("Banana plant");

        Flowers flowers = new Flowers();
        flowers.setName("Sunflowers");

        Garden garden = new Garden();
        garden.setName("Tripathi jee Garden");
        garden.setFlowers(flowers);
        garden.setPlants(plants);
        garden.setTrees(trees);


        System.out.println("Tripathi jee's garden name is : "+garden.getName());
        System.out.print("Tripathi jee is planting flowers : ");
        garden.flowers.planting();
        System.out.println("and name is " +garden.flowers.name);
        System.out.println("**************************************************");

        System.out.println("Tripathi jee is watering this"+garden.trees.name+" tree ");
        garden.trees.watering();
        System.out.println("**************************************************");

        System.out.println("Tripathi jee is cutting and watering the "+garden.plants.name+" plants in garden ");
        garden.plants.cutting();
        garden.plants.watering();



    }
}
