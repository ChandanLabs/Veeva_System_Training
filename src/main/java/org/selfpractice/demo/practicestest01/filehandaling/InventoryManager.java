package org.selfpractice.demo.practicestest01.filehandaling;

import java.io.File;
import java.io.IOException;

public class InventoryManager {

    int id;
    String name;
    int quantity;
    double price;

    public void createFile(String path) {

        File file = new File(path);
        try {
            boolean newFile = file.createNewFile();
            if (newFile) {
                System.out.println("File Created !" + path);
            }
            else {
                System.out.println("File already exists!" + path);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean addItems(int id, String name, int quantity, double price) {

        return false;
    }
    static void main() {
        String path = "./src/main/java/org/selfpractice/demo/practices/filehandaling/BasicsCSV.java";
    }
}
