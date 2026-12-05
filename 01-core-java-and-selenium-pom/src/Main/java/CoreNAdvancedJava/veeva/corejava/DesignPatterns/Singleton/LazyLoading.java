package CoreNAdvancedJava.veeva.corejava.DesignPatterns.Singleton;

import java.util.List;

public class LazyLoading {
    private String url;
    private static int maxPoolsize;
    private static String password;
    private static LazyLoading instace = null;
    private List<String> connections;


    public LazyLoading(String url, int maxPoolsize, String password) {
        this.url = url;
        this.maxPoolsize = maxPoolsize;
        this.password = password;
    }

    // Not a Thread safe
//    public static DbconnectionPool getInstance() {
//        if (instace == null) {
//            return new DbconnectionPool("url", maxPoolsize, password);
//        }
//        return instace;
//    }

    // Double locker
    public static LazyLoading getInstance() {
//        synchronized ()
        if (instace == null) {
            return new LazyLoading("url", maxPoolsize, password);
        }
        return instace;
    }

}
