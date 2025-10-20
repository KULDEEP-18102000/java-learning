//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Singleton instance1=Singleton.getInstance();
        System.out.println(instance1);

        Singleton instance2=Singleton.getInstance();
        System.out.println(instance2);
    }
}