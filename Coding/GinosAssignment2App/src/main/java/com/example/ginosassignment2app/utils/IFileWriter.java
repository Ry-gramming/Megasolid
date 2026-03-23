package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.User;

import java.io.File;
import java.io.IOException;
import java.util.List;

public interface IFileWriter {
    <T> void writeValueToJSON(List<T> updatedList, File file) throws IOException;
    boolean writeToFile(List<User> users, File file) throws IOException;
}
