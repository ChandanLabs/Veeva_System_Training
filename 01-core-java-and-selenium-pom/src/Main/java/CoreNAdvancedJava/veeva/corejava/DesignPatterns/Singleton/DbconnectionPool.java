package CoreNAdvancedJava.veeva.corejava.DesignPatterns.Singleton;

public class DbconnectionPool {
    static void main() {
        LazyLoading pool = new LazyLoading("abc", 10, "xyz");
        LazyLoading pool3 = LazyLoading.getInstance();
        EagerLoading pool2 = EagerLoading.getInstance();
    }
}