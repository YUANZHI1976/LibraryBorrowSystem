package com.library.service;

interface Borrowable {
    public abstract void borrow(String ISBN, String studentId);    // 图书借阅
    public abstract void returnBook(String recordId);    // 图书归还
}
