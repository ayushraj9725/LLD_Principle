package OopsJava.ClassAndObject;

public class House {

    // these are the properties or attributes of any house

    int houseNumber ;

    Room room ;

    int numberOfRoom ;

    String houseName ;

    String streetAddress ;

    String completeAddress ;

    // many more

    void allocateRoom(){
        System.out.println("room can be allocated !!"+room.roomNumber);
    }

    void sell(){
        System.out.println("house can be sell !!");
    }

    void buy(){
        System.out.println("house can be buy !!");
    }


    void setNumber(int number){
        this.houseNumber = number ;
    }

    int getNumber(){
        return this.houseNumber;
    }

    void setName(String name){
        this.houseName = name ;
    }

    String getName(){
        return this.houseName;
    }

    void setStreetAddress(String address){
        this.streetAddress = address ;
    }

    String getStreetAddress(){
        return this.streetAddress;
    }
}
