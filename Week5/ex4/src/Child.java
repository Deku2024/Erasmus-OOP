public class Child {
    Parent myParent = new Parent();

    public void callParent(){
        System.out.println(myParent.name);
    }
}
