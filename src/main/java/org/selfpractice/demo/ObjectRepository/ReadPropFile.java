package org.selfpractice.demo.ObjectRepository;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadPropFile {

    static void main() throws IOException {
        Properties prop = new Properties();
//        try {
//            FileInputStream file = new FileInputStream("C:\\Users\\chandan2005\\IdeaProjects\\automation\\src\\main\\java\\org\\selfpractice\\demo\\ObjectRepository\\config.properties");
//
//        }
//        catch (FileNotFoundException e) {
//            throw new RuntimeException(e);
//        }
        FileInputStream file = new FileInputStream("C:\\Users\\chandan2005\\IdeaProjects\\automation\\src\\main\\java\\org\\selfpractice\\demo\\ObjectRepository\\config.properties");
        prop.load(file);

        System.out.println(prop.getProperty("name"));
        String url = prop.getProperty("URL");
        System.out.println(url);

        String browerName = prop.getProperty("brower");
        System.out.println(browerName);
    }
}
