//Exercise 6 methods

public class Main {

    static float function(int n){
        float mult = 1;
        for( int i = 1; i <= n; i += 1){
            mult = mult * 7;
        }

        return 1/mult;
    }
    public static void main(String[] args){
        System.out.println(function(2));
    }
}
