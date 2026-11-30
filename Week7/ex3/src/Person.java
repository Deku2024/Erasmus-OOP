public class Person {
    private String firstName;
    protected String lastName;

    public Person(String firstName, String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName(){
        String out = this.firstName;
        return out;
    }

    public String getLastName(){
        String out = this.lastName;
        return out;
    }
}
