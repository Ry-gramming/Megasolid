package com.example.ginosassignment2app.utils;

import java.io.File;
import java.util.List;

public interface IFileWriter {
    <T> void writeValueToJSON(List<T> updatedList, File file);
}
