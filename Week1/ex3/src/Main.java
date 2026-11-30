import java.util.Scanner;

public class Main {
    public static void main(String args[]){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Input first number");
        int a = myScanner.nextInt();
        System.out.println("Input second number");
        int b = myScanner.nextInt();
        System.out.println("Input third number");
        int c = myScanner.nextInt();
        System.out.println("Input fourth number");
        int d = myScanner.nextInt();

        System.out.print("Sum of all numbers = ");
        System.out.println(a + b + c + d);
    }
}
