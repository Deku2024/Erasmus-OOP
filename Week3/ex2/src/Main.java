//Exercise 2 Arrays
import java.lang.Math;
import java.lang.reflect.Array;
import java.util.Arrays;

public class Main {
    public static void main(String[] args){
        int[] intArray = new int[20];
        for(int i = 0; i < 20; i += 1){
            intArray[i] = (int) (Math.random() * 101);
        }
        System.out.println("Resulting Array = " + Arrays.toString(intArray));
        float sum = 0;
        for(int i : intArray){
            sum += i;
        }

        System.out.print("Array mean = ");
        System.out.println(sum/20);
    }
}
