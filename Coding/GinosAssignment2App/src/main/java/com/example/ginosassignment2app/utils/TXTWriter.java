package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Recordable;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.List;

/**
 * This class handles the writing of TXT files using a buffered writer
 */
public class TXTWriter implements IFileWriter{
    @Override
    public <T extends Recordable> boolean writeValueToFile(List<T> updatedList, File file) {
        try(BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file))){
            for(T record : updatedList){
                bufferedWriter.write(record.toString());
                bufferedWriter.newLine();
            }
        }catch(Exception e){
            System.out.println("Unable to write to file");
        }

        return false;
    }
}
