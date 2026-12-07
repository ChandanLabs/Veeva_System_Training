package CoreNAdvancedJava.veeva.java.Filehandling;

import java.io.File;

public class FolderPractice {
    static void main() {
        //calling the method createNewFolder
        String path = "C:\\Users\\chandan2005\\Desktop\\veeva\\mytestdemo";
        createNewFolder(path);

        //checking whether the file exists or not
        boolean fileExists = checkExistence(path);
        System.out.println(fileExists);

    /*
        //File Rename
        String newPath = "C:\\Users\\chandan2005\\Desktop\\veeva\\mytestdemo1";
        renameFolder(path, newPath);

     */

        //
    }

    //Creating new folder
    public static void createNewFolder(String path) {
        File file = new File(path);

        if (!file.exists()) {
            file.mkdir();
            System.out.println("Folder created successfully" + file);
        }
    }

    //Checking the existence of the folder
    public static boolean checkExistence(String path) {
        File file = new File(path);
        return file.exists();
    }

    //Rename the folder form older path to new path
    public static void renameFolder(String olderPath, String newPath) {
        File Olderfile = new File(olderPath);
        File Newerfile = new File(newPath);

        if (Olderfile.exists()) {
            Olderfile.renameTo(Newerfile);
            System.out.println("File renamed Successfully" + Newerfile);
        }
    }


}
