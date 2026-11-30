//Exercise 2 constructors

public class Person {
    private String firstName;
    private String lastName;
    
    public Person(String firstName, String lastName){
        firstName = firstName;
        lastName = lastName;

        //This won't change the class field because java asume without the this I'm refering to the parameters of the constructor 
        //That's why we use the this. 
    }
}
