//Excersice 1 Static fields and methods

import java.security.Permissions;

public class Main {
    public static void main(String[] args){
        System.out.println("No objects created");
        System.out.println("Count = " + Person.getCount());
        Person person1 = new Person("Jhon", "Doe");
        System.out.println("After creating 1 object = " + Person.getCount());
        Person person2 = new Person("Jhon", "Doe");
        System.out.println("After creating 2 objects = " + Person.getCount());
    }
}
