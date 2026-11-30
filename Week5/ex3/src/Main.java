public class Main {
    public static void main(String[] args){
        Person myPerson = new Person("Pepe", "1234");
        System.out.println(myPerson.name);
        System.out.println(myPerson.password);
    }

    //This won't compile because you're trying to access to a private atributte outside of the class
}
