package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Readable;
import com.sun.source.tree.ReturnTree;

import java.io.File;
import java.io.IOException;
import java.util.List;

/**
 * Interface defines the methods that the file reader must implement.
 */
public interface IFileReader {
     <T extends Readable> List<T> convertCurrentFile(Class<T> objectType, File file) throws IOException;


}
