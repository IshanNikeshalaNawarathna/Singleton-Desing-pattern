public class Singleton {

    private static Singleton insteton;

    private Singleton() {
    }

    public static Singleton getInstance() {
        if (insteton == null) {
            synchronized(Singleton.class){
                if (insteton == null) {
                    insteton = new Singleton();
                }
            }
        }
        return insteton;
    }
    
}
