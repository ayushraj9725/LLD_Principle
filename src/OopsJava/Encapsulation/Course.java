package OopsJava.Encapsulation;

public class Course {

    // course have name identity and behavior
    private String name ;

    private String Id ;

    // no args constructor
    public Course(){

    }
    // args constructor
    public Course(String name , String Id){
        this.name = name ;
        this.Id = Id;
    }

    // setters and getters

    private void setName(String name){
        this.name = name ;
    }

    private String getName(){
        return this.name;
    }

    private void setId(String Id){
        this.Id = Id ;
    }

    private String getId(){
        return this.Id ;
    }
}
