package com.example.ginosassignment2app.utils;

import java.util.List;

public interface IRepository<T> {
    void clearMemory();
    List<T> getAll();
}
