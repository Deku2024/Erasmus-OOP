public class Car {

    private String brand;
    private String model;
    private int productionYear;

    public Car(){
        this.brand = "Default";
        this.model = "Default";
        this.productionYear = -1;
    }
    public Car(String brand, String model){
       this.brand = brand;
       this.model = model;
       this.productionYear = -1;
    }
    public Car(String brand, String model, int productionYear){
       this.brand = brand;
       this.model = model;
       this.productionYear = productionYear;
    }

    public String getBrand(){
        String out = this.brand;
        return out;
    }
    public String getModel(){
        String out = this.model;
        return out;
    }
    public int getYear(){
        int out = this.productionYear;
        return out;
    }
}
