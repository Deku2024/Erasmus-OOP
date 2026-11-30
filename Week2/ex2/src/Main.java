//Exercise 2 conditional statements
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Input first number");
        int a = myScanner.nextInt();
        System.out.println("Input second number");
        int b = myScanner.nextInt();
        System.out.println("Input third number");
        int c = myScanner.nextInt();

        int largest = a;

        if(b > largest){
            largest = b;
        }

        if(c > largest){
            largest = c;
        }

        System.out.print("Largest number = ");
        System.out.println(largest);
    }
}
