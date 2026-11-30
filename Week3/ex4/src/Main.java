//Exercise 2 Arraylists
import java.lang.Math;
import java.util.ArrayList;

public class Main {
    public static void main(String[] main){
        ArrayList<Double> myArrayList = new ArrayList<Double>();
        double min = 0.0;
        double max = 100.0;
        for(int i = 0; i < 10; i += 1){
            myArrayList.add(min + Math.random() * (max - min));
        }

        System.out.println("Resulting ArrayList = " + myArrayList.toString());

        System.out.print("Sum of the array = ");
        double sum = 0.0;
        for(int i = 0; i < myArrayList.size(); i += 1){
            sum += myArrayList.get(i);
        }
        System.out.println(sum);
    }
}
