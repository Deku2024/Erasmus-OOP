//Exercise 1 functions/methods

public class Main {

    static int sum(int n){
        int output = 0;
        for(int i = 1; i <= n; i += 1){
            output += i;
        }
        return output;
    }
    public static void main(String[] args){
        System.out.println(sum(50));
    }
}
