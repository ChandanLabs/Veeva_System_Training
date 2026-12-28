package org.selfpractice.demo.practicestest01.DesingnPatterns.singleTon;

public class Logger {
    private volatile static Logger instace;

    private Logger() {

    }

    static void log() {
        System.out.println("SingleTon Message");
    }

    static int getLogCount(int count) {
        return count;
    }
    public static Logger getInstance() {
        if (instace == null) {
            synchronized (Logger.class) {
                if (instace == null) {
                    instace =  new Logger();
                }
            }
        }
        return instace;
    }
}
