package com.example.ginosassignment2app.utils;

import com.sun.source.tree.ReturnTree;

import java.io.File;
import java.io.IOException;
import java.util.List;

public interface IFileReader {
     <T> List<T> convertCurrentFile(Class<T> objectType, File file) throws IOException;


}
