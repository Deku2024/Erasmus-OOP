public class Main {
    public static void main(String[] args){
        Car car1 = new Car();
        Car car2 = new Car("Mazda", "Miata");
        Car car3 = new Car("Opel", "Corsa", 2016);

        System.out.println("First car = " + car1.getBrand() + " " + car1.getModel() + " " + car1.getYear());
        System.out.println("Second car = " + car2.getBrand() + " " + car2.getModel() + " " + car2.getYear());
        System.out.println("Third car = " + car3.getBrand() + " " + car3.getModel() + " " + car3.getYear());
    }
}
