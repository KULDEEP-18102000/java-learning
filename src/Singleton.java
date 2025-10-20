public class Singleton {
    //Approach 1 -> Eager initialization
//    private static final Singleton instance=new Singleton();
//
//    private Singleton(){
//        System.out.println("no one can called");
//    }
//
//    public static Singleton getInstance(){
//        return instance;
//    }

    //Approach 2 -> initialize when needed
//    private static Singleton instance;
//
//    private Singleton(){
//        System.out.println("no one can called");
//    }
//
//    public static Singleton getInstance(){
//        if(instance==null){
//            instance=new Singleton();
//            System.out.println("initialized instance in getinstance");
//        }
//        return instance;
//    }

    //Approach 3 -> Thread safe singleton with synchronization
    private static Singleton instance;

    private Singleton(){
        System.out.println("no one can called");
    }

//    public static synchronized Singleton getInstance(){
//        if(instance==null){
//            instance = new Singleton();
//        }
//        return instance;
//    }

    //Approach 4 -> double check locking -> put lock only when not intialized
    public static Singleton getInstance(){
        if(instance==null){
            synchronized (Singleton.class){
                if(instance==null){
                    instance=new Singleton();
                }
            }
        }
        return instance;
    }
}
