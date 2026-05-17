package com.example.finalproject.DBC;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface TextDao {

    @Insert
    public  long  insertText(TextDBS textDBS);

    @Update
    public void updateText(TextDBS textDBS);

    @Delete
    public  void Delete(TextDBS textDBS);

    // קבלת כל הטקסטים
    @Query("SELECT *FROM TextDBS WHERE musicianId=:musicianId")
    LiveData<List<TextDBS>> getAllTexts(int musicianId);



    @Query("SELECT *FROM TextDBS WHERE textId=:id AND musicianId=:musicianId")
    TextDBS getTextById(int id,int musicianId);

}
