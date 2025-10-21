public class Box<T> {
    private T value;

    public T getValue(){
        return this.value;
    }

    public void setValue(T val){
        this.value=val;
    }
}
