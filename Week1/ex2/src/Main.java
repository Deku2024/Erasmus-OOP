import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Input first String");
        String firstString = myScanner.nextLine();
        System.out.println("Input Second String");
        String secondString = myScanner.nextLine();

        System.out.print("Resulting string: ");
        System.out.println(firstString + " " + secondString);
    }
}
