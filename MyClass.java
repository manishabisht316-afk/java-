public class MyClass {
    public void publicMethod() { System.out.println("This is a public method"); }
    protected void protectedMethod() { System.out.println("This is a protected method"); }
    private void privateMethod() { System.out.println("This is a private method"); }
    public void callPrivate() { privateMethod(); }

    public static void main(String[] args) {
        MyClass obj = new MyClass();
        obj.publicMethod();
        obj.protectedMethod();
        obj.callPrivate();
    }
}

