package com.library.entity;

import java.io.Serializable;
import java.math.BigInteger;

public class BorrowRecord implements Serializable {
    private int ID;    // ID
    private BigInteger student_ID;    // 读者学号
    private Book book;    // 关联图书
    private String ISBN;    // 书籍标识
    private String borrowing_Time;    // 借阅时间
    private String return_Time;    // 应归还时间
    private String status;    // 归还状态

    public BorrowRecord() {}

    public BorrowRecord(int ID, BigInteger student_ID, Book book, String ISBN, String borrowing_Time, String return_Time , String status) {
        this.ID = ID;
        this.student_ID = student_ID;
        this.book = book;
        this.ISBN = ISBN;
        this.borrowing_Time = borrowing_Time;
        this.return_Time = return_Time;
        this.status = status;
    }

    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    public BigInteger getStudent_ID() {
        return student_ID;
    }

    public void setStudent_ID(BigInteger student_ID) {
        this.student_ID = student_ID;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getBorrowing_Time() {
        return borrowing_Time;
    }

    public void setBorrowing_Time(String borrowing_Time) {
        this.borrowing_Time = borrowing_Time;
    }

    public String getReturn_Time() {
        return return_Time;
    }

    public void setReturn_Time(String return_Time) {
        this.return_Time = return_Time;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String toString() {
        return "ID：" + this.ID + " 读者学号：" + this.student_ID + " 图书名称：" + this.book.getTitle() + " 图书ISBN：" + this.book.getISBN() + " 借阅时间：" + this.borrowing_Time + " 应归还时间：" + this.return_Time + " 归还状态：" + this.status;
    }
}
