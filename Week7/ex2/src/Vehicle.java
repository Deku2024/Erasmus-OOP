import java.util.Objects;

public class Vehicle {
    private String brand;
    private String model;
    private int yearOfProduction;

    public Vehicle(String brand, String model, int yearOfProduction){
        if(brand == null){
            this.brand = "";
        }
        else{
            this.brand = brand;
        }
        
        if(model == null){
            this.model = "";
        }
        else{
            this.model = model;
        }
        if(yearOfProduction < 0){
            this.yearOfProduction = 0;
        }
        else{
            this.yearOfProduction = yearOfProduction;
        }
        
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
        int out = this.yearOfProduction;
        return out;
    }

    @Override
    public String toString(){
        return "Vehicle: " + this.getBrand() + " " + this.getModel() + ", Year: " + this.getYear();
    }

    @Override
    public boolean equals(Object obj){
        if(this.getClass() != obj.getClass()){
            return false;
        }
        Vehicle other = (Vehicle) obj;
        if(!this.getBrand().equals(other.getBrand())){
            return false;
        }
        if(!this.getModel().equals(other.getModel())){
            return false;
        }
        if(this.getYear() != other.getYear()){
            return false;
        }
        return true;

    }

    @Override
    public int hashCode(){
        return Objects.hash(brand, model, yearOfProduction);
    }
}
