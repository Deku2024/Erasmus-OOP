
public class Car {
    private String brand;
    private String model;
    private int speed;

    public Car(String brand, String model, int speed){
        this.brand = brand;
        this.model = model;
        this.speed = speed;
    }

    public void accelerate(int n){
        this.speed += n;
    }

    public void decelerate(int n){
        this.speed -= n;
        if(this.speed < 0){
            this.speed = 0;
        }
    }

    public int getSpeed(){
        int out = this.speed;
        return out;
    }
}
