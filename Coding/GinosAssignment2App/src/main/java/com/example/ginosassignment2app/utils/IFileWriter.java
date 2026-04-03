package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Recordable;
import com.example.ginosassignment2app.models.User;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**...
 * Interface defines the methods that the file writer must implement.
 */
public interface IFileWriter {
    <T extends Recordable> void writeValueToJSON(List<T> updatedList, File file) throws IOException;
}
