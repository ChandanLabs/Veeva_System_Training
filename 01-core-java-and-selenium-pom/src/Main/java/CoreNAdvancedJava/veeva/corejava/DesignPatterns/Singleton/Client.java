package CoreNAdvancedJava.veeva.corejava.DesignPatterns.Singleton;

public class Client {

    DbconnectionPool pool1 = new DbconnectionPool("xyz", 10, "abc");

    DbconnectionPool pool2 = DbconnectionPool.getInstance();
}
