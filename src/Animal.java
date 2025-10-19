public interface Animal {
    void sound();
}

class Dog implements Animal{
    public void sound(){
        System.out.println("bark");
    }
}

class Lion implements Animal{
    public void sound(){
        System.out.println("roar");
    }
}
