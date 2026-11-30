//Exercise 1 ArrayList
import java.util.ArrayList;
import java.lang.Math;

public class Main {
    public static void main(String[] args){
        ArrayList<Integer> myArrayList = new ArrayList<Integer>();
        for(int i = 0; i < 10; i += 1){
            myArrayList.add((int)(Math.random()*101));
        }
        System.out.println("Resulting arrayList" + myArrayList.toString());
        System.out.println("Reverse order");
        for(int i = myArrayList.size() - 1; i >= 0; i -= 1){
            System.out.println(myArrayList.get(i));
        }
    }
}
