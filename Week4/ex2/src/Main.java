
public class Main {
    public static void main(String[] args){
        Car myCar = new Car("Mazda", "Miata", 100);
        System.out.println("Initial speed " + myCar.getSpeed());
        myCar.decelerate(90);
        System.out.println("Speed after decelaration " + myCar.getSpeed());
        myCar.accelerate(40);
        System.out.println("Speed after acceleration " + myCar.getSpeed());
    }
}
