//Exercise 2 toString, equals and hashCode Methods

public class Main {
    public static void main(String[] args){
        Person newPerson = new Person("Paco", "Perez", 40);

        System.out.println(newPerson.toString());

        Person person2 = new Person("Paco", "Perez", 40);
        Person person3 = new Person("Pepe", "Garcia", 20);

        System.out.println(newPerson.equals(person2));
        System.out.println(newPerson.equals(person3));
    }
}
