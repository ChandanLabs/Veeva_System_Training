package com.qa.utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class CsvUtils {

    public static Object[][] readCSVData(String Path) {
        List<Object[]> records = new ArrayList<>();
/*
        try {
            BufferedReader br = new BufferedReader(new FileReader(Path));

            String line;
            boolean Header = true;

            while ((line = br.readLine()) != null) {
                if (Header) {
                    Header = false;
                    continue;
                }
                String[] values = line.split(",",3);
                records.add(values);

            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return  records.toArray(new Object[0][]);

 */
        CSVFormat format = CSVFormat.DEFAULT.builder()
                .setHeader()
                .setSkipHeaderRecord(true)
                .get();
        try (FileReader fileReader = new FileReader(Path);
             CSVParser parser = format.parse(fileReader)
        ){
            for (CSVRecord record : parser){
                records.add(record.toList().toArray());
            }

        }catch (IOException e){
            System.out.println(e.getMessage());
        }

        return  records.toArray(new Object[0][]);

    }
}
