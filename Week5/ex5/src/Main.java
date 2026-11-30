//Excersise 3 Access Modifiers

public class Main {
    public static void main(String[] args){
        Car myCar = new Car();
        myCar.engineFailure();
    }
}
//This won't compile because you're trying to access a private method outside the class