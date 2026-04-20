package com.example.ginosassignment2app.utils;

import com.example.ginosassignment2app.models.Transaction;

public interface IWritableRepo<T> extends IRepository<T> {
    boolean add(T item);
}
