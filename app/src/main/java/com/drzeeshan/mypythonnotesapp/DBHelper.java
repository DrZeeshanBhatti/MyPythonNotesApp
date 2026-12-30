package com.drzeeshan.mypythonnotesapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

/*
 * Simple SQLiteOpenHelper to store chapters and topics.
 * This also inserts sample data on first run.
 */
public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "notesdb";
    private static final int DB_VERSION = 1;

    // Tables
    private static final String TBL_CHAPTERS = "chapters";
    private static final String TBL_TOPICS = "topics";

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // create chapters table
        String createChapters = "CREATE TABLE " + TBL_CHAPTERS +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT)";
        db.execSQL(createChapters);

        // create topics table: each topic belongs to a chapter and has pdf resource name
        String createTopics = "CREATE TABLE " + TBL_TOPICS +
                " (id INTEGER PRIMARY KEY AUTOINCREMENT, chapter_id INTEGER, topic_number INTEGER, title TEXT, pdf_name TEXT)";
        db.execSQL(createTopics);

        // Insert sample chapters and topics
        insertSampleData(db);
    }

    private void insertSampleData(SQLiteDatabase db) {
        // Sample Chapter 1: Introduction
        ContentValues v = new ContentValues();
        v.put("name", "Introduction");
        long ch1 = db.insert(TBL_CHAPTERS, null, v);

        // Sample topics for chapter 1
        insertTopic(db, (int)ch1, 1, "Python Overview", "topic1"); // corresponds to res/raw/topic1.pdf
        insertTopic(db, (int)ch1, 2, "Installation & Setup", "topic2");

        // Sample Chapter 2: Basics
        v = new ContentValues();
        v.put("name", "Basics");
        long ch2 = db.insert(TBL_CHAPTERS, null, v);

        insertTopic(db, (int)ch2, 1, "Variables & Types", "topic3");
        insertTopic(db, (int)ch2, 2, "Control Flow", "topic4");
    }

    private void insertTopic(SQLiteDatabase db, int chapterId, int number, String title, String pdfName) {
        ContentValues tv = new ContentValues();
        tv.put("chapter_id", chapterId);
        tv.put("topic_number", number);
        tv.put("title", title);
        tv.put("pdf_name", pdfName);
        db.insert(TBL_TOPICS, null, tv);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // for teaching sample we drop and recreate
        db.execSQL("DROP TABLE IF EXISTS " + TBL_TOPICS);
        db.execSQL("DROP TABLE IF EXISTS " + TBL_CHAPTERS);
        onCreate(db);
    }

    // Read all chapters
    public List<Chapter> getAllChapters() {
        List<Chapter> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, name FROM " + TBL_CHAPTERS, null);
        if (c.moveToFirst()) {
            do {
                int id = c.getInt(0);
                String name = c.getString(1);
                list.add(new Chapter(id, name));
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }

    // Get topics by chapter id
    public List<Topic> getTopicsByChapter(int chapterId) {
        List<Topic> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT id, chapter_id, topic_number, title, pdf_name FROM " + TBL_TOPICS + " WHERE chapter_id=?",
                new String[]{String.valueOf(chapterId)});
        if (c.moveToFirst()) {
            do {
                int id = c.getInt(0);
                int chId = c.getInt(1);
                int num = c.getInt(2);
                String title = c.getString(3);
                String pdf = c.getString(4);
                list.add(new Topic(id, chId, num, title, pdf));
            } while (c.moveToNext());
        }
        c.close();
        return list;
    }
}
