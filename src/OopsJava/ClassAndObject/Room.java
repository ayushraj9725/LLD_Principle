package OopsJava.ClassAndObject;

public class Room {

    int roomNumber ;

    void clean(){
        System.out.println("Clean the room ");
    }

    void setRoomNumber(int number){
        this.roomNumber = number ;
    }

    int getRoomNumber(){
        return this.roomNumber;
    }
}
