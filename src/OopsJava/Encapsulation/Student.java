package OopsJava.Encapsulation;

// making a class of student

public class Student {

    // they have name , identity and behavior
    private String name ;

    private String Id ;

    // and many thing can include here

    // no args constructor
    public Student(){

    }
    // args constructor
    public Student(String name , String Id){
        this.name = name ;
        this.Id = Id;
    }

    // behavior
    public void attendClass(){
        System.out.println("Student can attend class ");
    }

    public void play(){
        System.out.println("Student can play ");
    }
    // and many more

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
