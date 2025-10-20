public class Employee {
    String name;
    int age;

    Employee(){
        this("unknown",5);
        System.out.println("constuctor 1 called");
    }

    Employee(String name,int age){
        System.out.println("constructor 3 called");
        this.name=name;
        this.age=age;
    }

    void getInformation(){
        System.out.println("Employee name is "+name+"age is"+age);
    }
}

class Developer extends Employee{
    String name;
    int age;
    String tech;
    Developer(String name,int age,String tech){
        super();
        this.tech=tech;
    }
}
