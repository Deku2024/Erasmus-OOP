//Exercise 1 conditional statements
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Input the number");
        int a = myScanner.nextInt();
        boolean output = false;
        if (a % 2 == 0){
            output = true;
            }
        if (output){
            System.out.println("This number is even");
        }    

        else{
            System.out.println("This number is odd");
        }
    }
}
