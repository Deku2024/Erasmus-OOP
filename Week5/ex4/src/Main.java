public class Main {
    public static void main(String[] args){
        Child myChild = new Child();
        myChild.callParent();
    }
}
//You can access the protected attribute because child is in the same package as Parent 