public class Main {
    public static void main(String[] args) {
        Hammer h = new Hammer("Claw hammer");
        System.out.println(h.getName());
    }
    //It Doesn't cause any errors because the classes are in the same package, if it was private, it wouldn' compile
}