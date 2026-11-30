import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Input length of the square side");
        int a = myScanner.nextInt();
        System.out.print("Area of the square (a*a)= ");
        System.out.println(a * a);
    }
}
