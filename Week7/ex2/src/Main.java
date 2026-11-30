//Exercise 2 toString, equals and hashCode Methods

public class Main {
    public static void main(String[] args){
        Vehicle vehicle1 = new Vehicle("Opel", "Corsa", 2016);
        Vehicle vehicle2 = new Vehicle("Opel", "Corsa", 2016);
        Vehicle vehicle3 = new Vehicle("Mazda", "Miata", 1990);

        System.out.println(vehicle1.toString());
        System.out.println(vehicle1.equals(vehicle2));
        System.out.println(vehicle1.equals(vehicle3));
    }
}
