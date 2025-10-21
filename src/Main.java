//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //static inner class
//        Outer.Inner obj=new Outer.Inner();
//        obj.display();

        //Member inner class
//        Outer outer=new Outer();
//        Outer.Inner inner=outer.new Inner();
//        inner.display();

        //Anonymous Inner class
        Greeting obj=new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("hello from kuldeep");
            }
        };
        obj.sayHello();
    }
}