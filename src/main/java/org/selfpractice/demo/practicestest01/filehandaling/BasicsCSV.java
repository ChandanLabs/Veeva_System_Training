package org.selfpractice.demo.practicestest01.filehandaling;

import java.io.*;

public class BasicsCSV {
    static void main() {
        //src/main/java/org/selfpractice/demo/practices/filehandaling
        File myFolder = new File(".//src/main/java/org/selfpractice/demo/practices/filehandaling/practice");

        String path = ".//src/main/java/org/selfpractice/demo/practices/filehandaling/student.csv";
        if (myFolder.mkdir()) {
            System.out.println("Folder created Successfully"+myFolder.getName());
        }
        else {
            System.out.println("Folder Already exists in the "+myFolder.getAbsolutePath());
        }
       File file = new File(path);
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        try {
            FileWriter fileWriter = new FileWriter(path, true);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);

            bufferedWriter.write("Hello, This is chandan!");
            bufferedWriter.write("Name, ID, Course");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
