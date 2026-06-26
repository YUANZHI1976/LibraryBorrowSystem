package com.library.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Book implements Serializable, Comparable<Book>  {
    private String ISBN;    // 标识
    private String title;    // 书名
    private String author;    // 作者
    private BigDecimal price;    // 价格
    private int inventory_Quantity;    // 库存数量
    private String publication_Date;    // 出版日期

    public Book() {}

    public Book (String ISBN,String title,String author,BigDecimal price,int inventory_Quantity,String  publication_Date) {
        this.ISBN = ISBN;
        this.title = title;
        this.author = author;
        this.price = price.setScale(2, RoundingMode.HALF_UP);
        this.inventory_Quantity = inventory_Quantity;
        this.publication_Date = publication_Date;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getQuantity() {
        return inventory_Quantity;
    }

    public void setQuantity(int quantity) {
        this.inventory_Quantity = quantity;
    }

    public String  getPublication_Date() {
        return publication_Date;
    }

    public void setPublication_Date(String publication_Date) {
        this.publication_Date = publication_Date;
    }

    @Override
    public String toString() {
        return "ISBN:" + this.ISBN +" 书名：" + this.title + " 作者：" + this.author + " 价格：" + this.price + " 库存数量：" + this.inventory_Quantity + " 出版日期：" + this.publication_Date;
    }

    @Override
    public int compareTo(Book book) {
        // 直接用String的compareTo获得字典序结果
        return this.ISBN.compareTo(book.ISBN);    // 未学过字典序排序
    }
}
