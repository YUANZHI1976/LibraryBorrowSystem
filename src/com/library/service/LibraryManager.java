package com.library.service;

import com.library.entity.Book;
import com.library.entity.BorrowRecord;
import com.library.exception.BookNotFoundException;
import com.library.exception.StockInsufficientException;
import com.library.util.Dateprocessing;
import com.library.util.Link;
import com.library.util.Validation;

import java.io.*;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Date;
import java.util.Scanner;

public class LibraryManager implements Borrowable {
    private static LibraryManager library = new LibraryManager();    // 唯一实例化对象
    Scanner sc = new Scanner(System.in);    // 输入工具对象
    // 日志文件
    File log = new File("C:" + File.separator + "Users" + File.separator + "86183" + File.separator + "Desktop" + File.separator + "LibraryBorrowSystem" + File.separator + "LibraryBorrowSystem" + File.separator + "data" + File.separator + "operation.log");
    // Book类序列化文件
    File bookObject = new File("C:" + File.separator + "Users" + File.separator + "86183" + File.separator + "Desktop" + File.separator + "LibraryBorrowSystem" + File.separator + "LibraryBorrowSystem" + File.separator + "data" + File.separator + "book.ser");
    // Record类序列化文件
    File borrowObject = new File("C:" + File.separator + "Users" + File.separator + "86183" + File.separator + "Desktop" + File.separator + "LibraryBorrowSystem" + File.separator + "LibraryBorrowSystem" + File.separator + "data" + File.separator + "record.ser");
    Link<Book> bookLink = new Link<Book>();    // 图书链表
    Link<BorrowRecord> borrowLink = new Link<BorrowRecord>();    // 借阅列表

    // 私有化构造方法
    private LibraryManager() {}

    // 返回对象
    public static LibraryManager getInstance() {
        return library;
    }
// 图书模块
    // 添加图书
    public void addBook() {
        // 输入ISBN
        System.out.println("请输入ISBN");
        System.out.print("格式：年份+语言（中文为001，英文为002）+类别（小说为001，文学为002）+细分类（历史为001，科幻为002）：");
        String ISBN = sc.next();

        // ISBN校验
        for (int x = 0;x < 3;x++){
            if (Validation.validationISBN(ISBN)) {
                break;
            } else {
                System.out.println("不符合格式，请重新输入，您还有" + (3 - (x + 1) + "次输入机会！"));
                System.out.print("格式：年份+语言（中文为001，英文为002）+类别（小说为001，文学为002）+细分类（历史为001，科幻为002）：");
                ISBN = sc.next();
            }
        }

        // 输入其他数据
        System.out.print("请输入书名：");
        String title = sc.next();
        System.out.print("请输入作者：");
        String author = sc.next();
        System.out.print("请输入价格：");
        BigDecimal price = new BigDecimal(sc.nextDouble());
        System.out.print("请输入库存数量：");
        int inventory_Quantity = sc.nextInt();

        Book newBook = new Book(ISBN,title,author,price,inventory_Quantity, Dateprocessing.formatting(new Date()));
        // 添加至链表并判断
        if (bookLink.add(newBook)) {
            System.out.println("新增成功！");
            try {
                FileWriter logWriter = new FileWriter(log,true);
                logWriter.write(Dateprocessing.formatting(new Date()) + " - 新增图书 - ISBN：" + ISBN + " 《" + title + "》" + "\n");
                logWriter.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("新增失败！");
        };
    }

    // 删除图书
    public void deleteBook(String ISBN) {
        Book[] bookArray = new Book[bookLink.linkLength()];
        bookLink.toArray(bookArray);
        for (int index = 0;index < bookArray.length;index++) {
            if (bookArray[index].getISBN().equals(ISBN)){
                if (bookLink.remove(index)) {
                    System.out.println("删除成功！");
                    try {
                        FileWriter logWriter = new FileWriter(log,true);
                        logWriter.write(Dateprocessing.formatting(new Date()) + " - 删除图书 - ISBN：" + bookArray[index].getISBN() + " 《" + bookArray[index].getTitle() + "》" + "\n");
                        logWriter.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;
                } else {
                    System.out.println("删除失败！");
                    break;
                }
            } else if (index == bookArray.length - 1) {
                System.out.println("未找到目标书籍！");
            }
        }
    }

    // 图书查询
    public void bookInquire(String ISBN) {
        if (Validation.validationISBN(ISBN)) {
            Book[] bookArray = new Book[bookLink.linkLength()];
            bookLink.toArray(bookArray);
            try {
                for (int x = 0;x < bookArray.length;x++) {
                    if (bookArray[x].getISBN().equals(ISBN)) {
                        System.out.println("目标书籍：" + "\n" + bookArray[x].toString());
                        return;
                    } else if (x == bookArray.length - 1) {
                        throw new BookNotFoundException("未找到目标书籍");
                    }
                }
            } catch (BookNotFoundException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("非有效ISBN！");
        }
    }

    // 全部图书
    public void allBook() {
        bookLink.traveled_Through();
    }

    // Book类序列化
    public void serializableBook() {
        Book[] bookArray = new Book[bookLink.linkLength()];
        bookLink.toArray(bookArray);
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(bookObject))) {
            for (int x = 0;x < bookArray.length;x++) {
                objectOutputStream.writeObject(bookArray[x]);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Book类反序列化
    public void deserializationBook() {
        if (bookObject.length() != 0) {
            try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(bookObject))) {
                while (true) {
                    try {
                        Object book = objectInputStream.readObject();
                        bookLink.add((Book) book);
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }

// 借阅模块
    // 图书借阅
    @Override
    public void borrow(String ISBN, String studentId){
        if (Validation.validationISBN(ISBN) && Validation.validationStudentID(studentId)) {
            Book[] bookArray = new Book[bookLink.linkLength()];
            bookLink.toArray(bookArray);
            try {
                for (int x = 0;x < bookArray.length;x++) {
                    if (bookArray[x].getISBN().equals(ISBN)) {
                        try {
                            if (bookArray[x].getQuantity() > 1) {
                                borrowBook(ISBN);
                                borrowLink.add(new BorrowRecord(Integer.parseInt("202600" + (borrowLink.linkLength() + 1)),new BigInteger(studentId),bookArray[x],bookArray[x].getISBN(),Dateprocessing.formatting(new Date()),Dateprocessing.deduce(new Date()),"未归还"));
                                System.out.println("借阅成功！");
                                try {
                                    FileWriter logWriter = new FileWriter(log,true);
                                    logWriter.write(Dateprocessing.formatting(new Date()) + " - 借阅图书 - ISBN：" + ISBN + " 《" + bookArray[x].getTitle() + "》" + "\n");
                                    logWriter.close();
                                } catch (IOException e) {
                                    e.printStackTrace();
                                }
                                return;
                            } else {
                                throw new StockInsufficientException("库存不足，无法借阅！");
                            }
                        } catch (StockInsufficientException e) {
                            e.printStackTrace();
                        }
                    } else if (x == bookArray.length - 1) {
                        throw new BookNotFoundException("未找到目标书籍");
                    }
                }
            } catch (BookNotFoundException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("ISBN或学号无效！");
        }
    }

    // 图书归还
    @Override
    public void returnBook(String recordId) {
        BorrowRecord[] borrowArray = new BorrowRecord[borrowLink.linkLength()];
        borrowLink.toArray(borrowArray);
        try {
            for (int x = 0;x < borrowArray.length;x++) {
                if (borrowArray[x].getStudent_ID().toString().equals(recordId)) {
                    borrowArray[x].setStatus("已归还");
                    borrowArray[x].getBook().setQuantity(borrowArray[x].getBook().getQuantity() + 1);
                    System.out.println("归还成功！");
                    try {
                        FileWriter logWriter = new FileWriter(log,true);
                        logWriter.write(Dateprocessing.formatting(new Date()) + " - 归还图书 - ISBN：" + borrowArray[x].getBook().getISBN() + " 《" + borrowArray[x].getBook().getTitle() + "》" + "\n");
                        logWriter.close();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else if (x == borrowArray.length - 1) {
                    throw new BookNotFoundException("借阅记录不存在！");
                }
            }
        } catch (BookNotFoundException e) {
            e.printStackTrace();
        }
    }

// 库存修改
    // 借阅图书
    public boolean borrowBook(String ISBN) {
        Book[] bookArray = new Book[bookLink.linkLength()];
        bookLink.toArray(bookArray);
        for (int x = 0;x < bookArray.length;x++) {
            if (bookArray[x].getISBN().equals(ISBN)) {
                bookArray[x].setQuantity((bookArray[x].getQuantity() - 1));
                return true;
            }
        }
        return false;
    }

    // 全部借阅记录查询
    public void borrowRecord(String studentId) {
        BorrowRecord[] borrowArray = new BorrowRecord[borrowLink.linkLength()];
        borrowLink.toArray(borrowArray);
        int y = 0;
        try {
            for (int x = 0;x < borrowArray.length;x++) {
                if (borrowArray[x].getStudent_ID().toString().equals(studentId)) {
                    System.out.println(borrowArray[x].toString());
                    y++;
                } else if (x == borrowArray.length - 1 && y == 0) {
                    throw new BookNotFoundException("借阅记录不存在！");
                }
            }
        } catch (BookNotFoundException e) {
            e.printStackTrace();
        }
    }

    // BorrowRecord类序列化
    public void serializableBorrowRecord() {
        BorrowRecord[] borrowArray = new BorrowRecord[borrowLink.linkLength()];
        borrowLink.toArray(borrowArray);
        try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(borrowObject))) {
            for (int x = 0;x < borrowArray.length;x++) {
                objectOutputStream.writeObject(borrowArray[x]);
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // BorrowRecord类反序列化
    public void deserializationBorrowRecord() {
        if (borrowObject.length() != 0) {
            try(ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(borrowObject))) {
                while (true) {
                    try {
                        Object borrowRecord = objectInputStream.readObject();
                        borrowLink.add((BorrowRecord) borrowRecord);
                    } catch (EOFException e) {
                        break;
                    }
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e) {
                e.printStackTrace();
            } catch (ClassNotFoundException e) {
                throw new RuntimeException(e);
            }
        }
    }

// 返回链表对象
    public Link<Book> getBookLink() {
        return bookLink;
    }

    public Link<BorrowRecord> getborrowLink() {
        return borrowLink;
    }
}