public class Employee {
    String name;
    int age;
    Employee(String name,int age){
        this.name=name;
        this.age=age;
    }

    void getInformation(){
        System.out.println("Employee name is "+name+"age is"+age);
    }
}
