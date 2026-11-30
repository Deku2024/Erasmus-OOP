import java.util.Objects;

public class Person {
    private String firstName;
    private String lastName;
    private int age;

    public Person(String firstName, String lastName, int age){
        if(firstName == null){
            this.firstName = "";
        }
        else{
            this.firstName = firstName;
        }
         if(lastName == null){
            this.lastName = "";
        }
        else{
            this.lastName = lastName;
        }
        if(age < 0){
            this.age = 0;
        }
        else{
            this.age = age;
        } 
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

    @Override
    public String toString(){
        return "Person: " + getFirstName() + " " + getLastName() + ", Age: " + getAge();
    } 

    @Override
    public boolean equals(Object obj){

        if(obj.getClass() != this.getClass()){
            return false;
        }

        Person other = (Person) obj;
        if(!this.getFirstName().equals(other.getFirstName())){
            return false;
        }
        if(!this.getLastName().equals(other.getLastName())){
            return false;
        }
        if(this.getAge() != other.getAge()){
            return false;
        }

        return true;
    }

    @Override
    public  int hashCode(){
        return Objects.hash(firstName,lastName,age);
    }
}
