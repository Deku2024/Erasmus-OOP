//Exercise 4 constructors

public class Main {
    public static void main(String[] args){
        Person person1 = new Person("Pepe", "Suarez");
        Person person2 = new Person("Paco", "Gonzalez", 50);

        System.out.println("First Person: " + person1.getFirstName() + ", " + person1.getLastName() + ", " + person1.getAge());
        System.out.println("Second Person: " + person2.getFirstName() + ", " + person2.getLastName() + ", " + person2.getAge());
    }
}
