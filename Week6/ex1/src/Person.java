public class Person {

    private String firstName;
    private String lastName;
    private static int count = 0;
    
    public Person(String firstName, String lastName){
        sumCount();
        this.firstName = firstName;
        this.lastName = lastName;
    }

    private static void sumCount(){
        count += 1;
    }

    public static int getCount(){
        int out = count;
        return out;
    }
}
