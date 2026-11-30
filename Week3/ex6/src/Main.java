//Exercise 2 Strings
import java.util.Scanner;

public class Main {

    static boolean checkPalindrome(String a){
        int i = 0;
        int j = a.length() - 1;
        a = a.toLowerCase();
        while(i < j){
            if(a.charAt(i) != a.charAt(j)){
                return false;
            }
            i += 1;
            j -= 1;
        }
        return true;
    }
    public static void main(String[] args){
        Scanner myScanner = new Scanner(System.in);
        System.out.println("Input your string");
        String a = myScanner.nextLine();
        if(checkPalindrome(a)){
            System.out.println("This string is a palindrome");
        }
        else{
            System.out.println("This string isn`t a palindrome");
        }
    }
}
