public class Outer {
    //Static inner class
//    static class Inner{
//        void display(){
//            System.out.println("displaying the void method");
//        }
//    }


    //member Inner class
    private String message="myself kuldeep";
    class Inner{
        void display(){
            System.out.println("Intro is"+message);
        }
    }
}
