import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Input a:");
        int a = myScanner.nextInt();
        System.out.println("Input b:");
        int b = myScanner.nextInt();
        System.out.println("Input c:");
        int c = myScanner.nextInt();
        System.out.println("Input x:");
        int x = myScanner.nextInt();

        System.out.print("a + b - x^2 = ");
        System.out.println(a + b - x * x);

        System.out.print("(a - b)/(c - 3) = ");
        System.out.println((a - b)/(c - 3));

        System.out.print("3(4 + 5a)(b-c^3) = ");
        System.out.println(3*(4 + 5*a)*(b - c*c*c));
    }
}
