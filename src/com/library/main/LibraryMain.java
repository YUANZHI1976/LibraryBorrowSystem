package com.library.main;

import com.library.entity.Book;
import com.library.service.LibraryManager;
import com.library.util.DataBackupTask;
import com.library.util.PriceAscending;
import com.library.util.PriceDescending;
import com.library.util.PublicationDateAscending;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Date;
import java.util.Scanner;

public class LibraryMain {
    static Scanner sc = new Scanner(System.in);    // 输入工具对象
    static LibraryManager libraryManager = LibraryManager.getInstance();    //业务管理类对象

    public static void main(String[] args) {
        // 数据备份
        DataBackupTask.start();

        // 反序列化
        libraryManager.deserializationBook();
        libraryManager.deserializationBorrowRecord();

        // 启动介绍语
        System.out.println("欢迎使用<智能借阅管理系统>" + "\n" + "本系统系为中小型社区图书馆打造的终端式智能借阅管理系统，可实现图书管理、读者借阅、记录追踪、数据安全保障等业务，系统采用纯Java原生API实现，基于终端菜单式交互，数据持久化存储于本地文件，支持自动备份机制。");

        // 终端菜单
        for (;;) {
            System.out.println("\n" + "功能模块：" + "\n" + "【1.图书管理】 " + "\n" + "【2.借阅服务】" + "\n" + "【3.系统状态】" + "\n" + "【4.退出系统】");
            System.out.print("\n" + "请输入您需要进入的模块：");
            int module = sc.nextInt();
            switch (module) {
                case 1:
                    book_Menu();
                    break;

                case 2:
                    read_Menu();
                    break;

                case 3:
                    Runtime runtime = Runtime.getRuntime();
                    System.out.println("系统最大可用内存：" + (new BigDecimal(runtime.maxMemory()).divide(new BigDecimal(1024),2,BigDecimal.ROUND_HALF_UP)).divide(new BigDecimal(1024),2,BigDecimal.ROUND_HALF_UP) + "MB");
                    System.out.println("系统所有可用内存：" + (new BigDecimal(runtime.totalMemory()).divide(new BigDecimal(1024),2,BigDecimal.ROUND_HALF_UP)).divide(new BigDecimal(1024),2,BigDecimal.ROUND_HALF_UP) + "MB");
                    System.out.println("系统所有空余内存：" + (new BigDecimal(runtime.freeMemory()).divide(new BigDecimal(1024),2,BigDecimal.ROUND_HALF_UP)).divide(new BigDecimal(1024),2,BigDecimal.ROUND_HALF_UP) + "MB");
                    System.out.println("系统时间戳：" + new Date().getTime());
                    break;

                case 4:
                    libraryManager.serializableBook();
                    libraryManager.serializableBorrowRecord();
                    DataBackupTask.stop();
                    System.out.println("欢迎下次使用！");
                    return;

                default:
                    System.out.println("无效选择！");
                    break;
            }
        }
    }

    public static void book_Menu() {
        System.out.println("\n" + "图书管理：" + "\n" + "【1.新增图书】 " + "\n" + "【2.删除图书】" + "\n" + "【3.查询图书】" + "\n" + "【4.图书排序】" + "\n" + "【5.全部图书】" + "\n" + "【6.返回主菜单】");
        System.out.print("\n" + "请输入您需要进行的操作：");
        int module = sc.nextInt();
        switch (module) {
            case 1:
                libraryManager.addBook();
                break;

            case 2:
                System.out.print("请输入目标图书ISBN：");
                String ISBN = sc.next();
                libraryManager.deleteBook(ISBN);
                break;

            case 3:
                System.out.print("请输入目标图书ISBN：");
                ISBN = sc.next();
                libraryManager.bookInquire(ISBN);
                break;

            case 4:
                bookSort();
                break;

            case 5:
                libraryManager.allBook();
                break;

            case 6:
                return;

            default:
                System.out.println("无效选择！");
        }
    }

    public static void read_Menu() {
        System.out.println();
        System.out.println("\n" + "借阅服务：" + "\n" + "【1.借阅图书】 " + "\n" + "【2.归还图书】" + "\n" + "【3.借阅记录】" + "\n" + "【4.返回主菜单】");
        System.out.print("\n" + "请输入您需要进行的操作：");
        int module = sc.nextInt();
        switch (module) {
            case 1:
                System.out.print("请输入目标图书ISBN：");
                String ISBN = sc.next();
                System.out.print("请输入您的学号：");
                String studentId = sc.next();
                libraryManager.borrow(ISBN,studentId);
                break;

            case 2:
                System.out.print("请输入您的学号：");
                studentId = sc.next();
                libraryManager.returnBook(studentId);
                break;

            case 3:
                System.out.print("请输入您的学号：");
                studentId = sc.next();
                libraryManager.borrowRecord(studentId);
                break;

            case 4:
                return;

            default:
                System.out.println("无效选择！");
        }
    }

    public static void bookSort() {
        Book[] bookArray = new Book[libraryManager.getBookLink().linkLength()];
        System.out.println();
        System.out.println("\n" + "图书排序：" + "\n" + "【1.价格升序】 " + "\n" + "【2.价格降序】" + "\n" + "【3.出版日期升序】");
        System.out.print("\n" + "请输入您需要进行的操作：");
        int module = sc.nextInt();
        switch (module) {
            case 1:
                Arrays.sort(libraryManager.getBookLink().toArray(bookArray), new PriceAscending());
                for (int x = 0;x < bookArray.length;x++) {
                    if (x == 0) {
                        System.out.println("价格升序排序后数组：" + "\n" + bookArray[x]);
                    } else {
                        System.out.println(bookArray[x]);
                    }
                }
                break;

            case 2:
                Arrays.sort(libraryManager.getBookLink().toArray(bookArray), new PriceDescending());
                for (int x = 0;x < bookArray.length;x++) {
                    if (x == 0) {
                        System.out.println("价格降序排序后数组：" + "\n" + bookArray[x]);
                    } else {
                        System.out.println(bookArray[x]);
                    }
                }
                break;

            case 3:
                Arrays.sort(libraryManager.getBookLink().toArray(bookArray), new PublicationDateAscending());
                for (int x = 0;x < bookArray.length;x++) {
                    if (x == 0) {
                        System.out.println("出版日期升序排序后数组：" + "\n" + bookArray[x]);
                    } else {
                        System.out.println(bookArray[x]);
                    }
                }
                break;

            default:
                System.out.println("无效选择！");
                return;
        }
    }
}
