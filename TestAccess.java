
public class TestAccess {
    public static void main(String[] args) {
        MyClass obj = new MyClass();  
        obj.publicMethod();
        obj.protectedMethod();
        obj.callPrivate();
    }
}
