
package org.selfpractice.demo.practicestest01;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class InventoryManager {

    int id;
    String name;
    int quantity;
    double price;

    // Task 1: Create file if it doesn't exist
    static void createFile(String path) {
        File f = new File(path);

        try {
            if (f.createNewFile()) {
                System.out.println("File created successfully " + path);
            } else {
                System.out.println("File already exist" + path);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Task 2: Add items based on the id .
    static boolean addItems(String path, int id, String name,
                            int quantity, double price) {

        //checking id is exists or not
        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.isBlank() || line.startsWith("id,")) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data[0].equals(String.valueOf(id))) {
                    System.out.println("Item already exists!");
                    return false;
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // Append item to file
        try (BufferedWriter bw = new BufferedWriter(
                new FileWriter(path, true))) {

            bw.write(id + "," + name + "," + quantity + "," + price);
            bw.newLine();

            return true;

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Task 3: Load all the files
    static void loadAllFile(String path) {

        List<String[]> loadall = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.isBlank() || line.startsWith("id,")) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    loadall.add(data);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        for (String[] item : loadall) {
            System.out.println(String.join(" | ", item));
        }
    }

    //Read all records
    static List<String[]> readRecords(String path) {

        List<String[]> records = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line;

            while ((line = br.readLine()) != null) {

                if (line.isBlank() || line.startsWith("id,")) {
                    continue;
                }

                String[] data = line.split(",", -1);

                if (data.length == 4) {
                    records.add(data);
                }
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return records;
    }

    // Write records back to file
    static void writeRecords(String path, List<String[]> records) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {

            bw.write("id,name,quantity,price \n ");
            bw.write("Hello, This is Chandan");
            bw.newLine();

            for (String[] item : records) {
                bw.write(String.join(",", item));
                bw.newLine();
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // Task 4: Update quantity with the help of
    // id
     static boolean updateQuantity(String path, int id, int newQuantity) {

        List<String[]> records = readRecords(path);
        boolean found = false;

        for (String[] item : records) {

            if (item[0].equals(String.valueOf(id))) {
                item[2] = String.valueOf(newQuantity);
                found = true;
                break;
            }
        }

        if (!found) {
            return false;
        }
        writeRecords(path, records);
        return true;
    }

    // Task 5: Delete item using ID
    static boolean deleteItem(String path, int id) {

        List<String[]> records = readRecords(path);

        boolean removed = records.removeIf(
                item -> item[0].equals(String.valueOf(id)));

        if (!removed) {
            return false;
        }
        writeRecords(path, records);
        return true;
    }

    // Task 6: Create backup
    static void backup(String path) {

        File source = new File(path);

        File backupFile = new File(
                source.getParent(), "inventory.bak");

        try {
            // Copy source file to backup
            Files.copy(
                    source.toPath(),
                    backupFile.toPath(),
                    StandardCopyOption.REPLACE_EXISTING
            );

            // Make backup read-only
            boolean result = backupFile.setReadOnly();

            System.out.println("Backup created: " + result);

            // Check permissions
            System.out.println("Source canRead: " + source.canRead());
            System.out.println("Source canWrite: " + source.canWrite());

            System.out.println("Backup canRead: " + backupFile.canRead());
            System.out.println("Backup canWrite: " + backupFile.canWrite());

            // Try appending to backup
            try (BufferedWriter bw = new BufferedWriter(
                    new FileWriter(backupFile, true))) {

                bw.write("Testing backup write");
                bw.newLine();

            } catch (IOException e) {
                System.out.println("Backup write failed: " + e.getMessage());
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void main(String[] args) {

        String path = System.getProperty("user.dir") + "\\src\\main\\resources\\inventory.csv";

        createFile(path);

        boolean added = addItems(path, 1, "Laptop", 10, 50000);
        System.out.println("Added: " + added);

        loadAllFile(path);

        boolean updated = updateQuantity(path, 1, 20);
        System.out.println("Updated: " + updated);

        boolean deleted = deleteItem(path, 1);
        System.out.println("Deleted: " + deleted);

        backup(path);
    }
}
