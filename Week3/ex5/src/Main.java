//Exercise 1 Strings

import java.util.Scanner;

public class Main {

    static String reverseString(String a){
        String output =  new StringBuilder(a).reverse().toString();
        return output;
        
    }
    public static void main(String[] main){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Input your String");
        String reverse = myScanner.nextLine();
        System.out.println("Reversed String:" + reverseString(reverse));
    }
}
