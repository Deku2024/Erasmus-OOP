public class Person {
    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = 0;
    }
    public Person(String firstName, String lastName, int age){
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
    }

    public String getFirstName(){
        String out = this.firstName;
        return out;
    }

    public String getLastName(){
        String out = this.lastName;
        return out;
    }

    public int getAge(){
        int out = this.age;
        return out;
    }
}
