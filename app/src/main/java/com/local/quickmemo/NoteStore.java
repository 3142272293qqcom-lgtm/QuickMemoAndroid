package com.local.quickmemo;

import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

final class NoteStore extends SQLiteOpenHelper {
    private static NoteStore instance;
    static synchronized NoteStore get(Context c) {
        if (instance == null) instance = new NoteStore(c.getApplicationContext());
        return instance;
    }
    private NoteStore(Context c) { super(c, "notes.db", null, 1); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE notes (_id INTEGER PRIMARY KEY AUTOINCREMENT, body TEXT NOT NULL, modified INTEGER NOT NULL)");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) { throw new IllegalStateException("Unsupported migration"); }
    static final class Note {
        final long id, modified; final String body;
        Note(long id, String body, long modified) { this.id=id; this.body=body; this.modified=modified; }
        String title() { int i=body.indexOf('\n'); return (i<0?body:body.substring(0,i)).trim(); }
        String rest() { int i=body.indexOf('\n'); return i<0?"":body.substring(i+1).trim(); }
    }
    List<Note> all() {
        ArrayList<Note> out=new ArrayList<>();
        try(Cursor c=getReadableDatabase().query("notes",null,null,null,null,null,"modified DESC, _id DESC")) {
            while(c.moveToNext()) out.add(from(c));
        }
        return out;
    }
    Note find(long id) {
        try(Cursor c=getReadableDatabase().query("notes",null,"_id=?",new String[]{Long.toString(id)},null,null,null)) {
            return c.moveToFirst()?from(c):null;
        }
    }
    private Note from(Cursor c) { return new Note(c.getLong(c.getColumnIndexOrThrow("_id")),c.getString(c.getColumnIndexOrThrow("body")),c.getLong(c.getColumnIndexOrThrow("modified"))); }
    long save(long id,String body) {
        ContentValues v=new ContentValues(); v.put("body",body); v.put("modified",System.currentTimeMillis());
        if(id<0) return getWritableDatabase().insertOrThrow("notes",null,v);
        if(getWritableDatabase().update("notes",v,"_id=?",new String[]{Long.toString(id)})!=1) throw new IllegalStateException("Note no longer exists");
        return id;
    }
    void delete(long id) { getWritableDatabase().delete("notes","_id=?",new String[]{Long.toString(id)}); }
}
