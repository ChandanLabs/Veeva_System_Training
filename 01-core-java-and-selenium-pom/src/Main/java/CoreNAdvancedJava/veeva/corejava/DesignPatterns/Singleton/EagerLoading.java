package CoreNAdvancedJava.veeva.corejava.DesignPatterns.Singleton;

import java.util.List;

public class EagerLoading {
    private String url;
    private static int maxPoolsize;
    private static String password;
    private static final EagerLoading instance = null;
    private List<String> connections;


    public EagerLoading(String url, int maxPoolsize, String password) {
        this.url = url;
        this.maxPoolsize = maxPoolsize;
        this.password = password;
    }

    // Not a Thread safe : Egar Loading
    public static EagerLoading getInstance() {
        if (instance == null) {
            return new EagerLoading("url", maxPoolsize, password);
        }
        return instance;
    }
}
