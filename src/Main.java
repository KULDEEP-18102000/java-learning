//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Calculator c1=new Calculator();

        int sum1=c1.add(2,4);
        int sum2=c1.add(2,3,6);
        double sum3=c1.add(2.4,2.2);

        System.out.println("sum1"+sum1);
        System.out.println("sum2"+sum2);
        System.out.println("sum3"+sum3);
    }
}