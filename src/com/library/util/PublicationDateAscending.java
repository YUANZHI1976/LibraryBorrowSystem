package com.library.util;

import com.library.entity.Book;

import java.util.Comparator;

// 出版日期升序
public class PublicationDateAscending  implements Comparator<Book> {
    @Override
    public int compare(Book bk1, Book bk2) {
        if (Dateprocessing.dataTime(bk1.getPublication_Date()).getTime() > Dateprocessing.dataTime(bk2.getPublication_Date()).getTime()) {
            return 1;
        } else if (Dateprocessing.dataTime(bk1.getPublication_Date()).getTime() == Dateprocessing.dataTime(bk2.getPublication_Date()).getTime()) {
            return 0;
        } else {
            return -1;
        }
    }
}
