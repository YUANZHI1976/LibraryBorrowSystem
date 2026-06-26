package com.library.util;

import com.library.entity.Book;

import java.util.Comparator;

// 价格升序排序
public class PriceAscending implements Comparator<Book> {
    @Override
    public int compare(Book bk1, Book bk2) {
        if (bk1.getPrice().doubleValue() > bk2.getPrice().doubleValue()) {
            return 1;
        } else if (bk1.getPrice().doubleValue() == bk2.getPrice().doubleValue()) {
            return 0;
        } else {
            return -1;
        }
    }
}