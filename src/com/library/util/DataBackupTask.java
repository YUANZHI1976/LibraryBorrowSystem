package com.library.util;

import com.library.entity.Book;
import com.library.entity.BorrowRecord;
import com.library.service.LibraryManager;

import java.io.*;
import java.util.Calendar;
import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

public class DataBackupTask {
    static Timer timer = new Timer();
    public static void start() {
        LibraryManager libraryManager = LibraryManager.getInstance();    //业务管理类对象
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                String dateStr = Dateprocessing.backupFormatting(new Date());
                File backupBookFIle = new File("C:" + File.separator + "Users" + File.separator + "86183" + File.separator + "Desktop" + File.separator + "LibraryBorrowSystem" + File.separator + "LibraryBorrowSystem" + File.separator + "data" + File.separator + "backup" + File.separator + "book_backup_" + dateStr + ".ser");
                File backupBorrowFIle = new File("C:" + File.separator + "Users" + File.separator + "86183" + File.separator + "Desktop" + File.separator + "LibraryBorrowSystem" + File.separator + "LibraryBorrowSystem" + File.separator + "data" + File.separator + "backup" + File.separator + "borrow_backup_" + dateStr + ".ser");
                if (!backupBookFIle.getParentFile().exists()) {
                    backupBookFIle.getParentFile().mkdirs();
                }

                try {
                    if (!backupBookFIle.exists()) {
                        backupBookFIle.createNewFile();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }

                if (!backupBorrowFIle.getParentFile().exists()) {
                    backupBorrowFIle.getParentFile().mkdirs();
                }

                try {
                    if (!backupBorrowFIle.exists()) {
                        backupBorrowFIle.createNewFile();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }

                // Book类序列化
                Book[] bookArray = new Book[libraryManager.getBookLink().linkLength()];
                libraryManager.getBookLink().toArray(bookArray);
                try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(backupBookFIle))) {
                    for (int x = 0;x < bookArray.length;x++) {
                        objectOutputStream.writeObject(bookArray[x]);
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }

                // BorrowRecord类序列化
                BorrowRecord[] borrowArray = new BorrowRecord[libraryManager.getborrowLink().linkLength()];
                libraryManager.getborrowLink().toArray(borrowArray);
                try (ObjectOutputStream objectOutputStream = new ObjectOutputStream(new FileOutputStream(backupBorrowFIle))) {
                    for (int x = 0;x < borrowArray.length;x++) {
                        objectOutputStream.writeObject(borrowArray[x]);
                    }
                } catch (FileNotFoundException e) {
                    e.printStackTrace();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        };

        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);

        if (calendar.getTime().before(new Date())) {
            calendar.add(Calendar.DAY_OF_MONTH, 1);
        }
        Date firstTime = calendar.getTime();
        long period = 24 * 60 * 60 * 1000;

        timer.scheduleAtFixedRate(task, firstTime, period);
    }

    public static void stop() {
        if (timer != null) {
            timer.cancel();
        }
    }
}