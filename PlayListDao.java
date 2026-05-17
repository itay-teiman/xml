package com.example.finalproject.DBC;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PlayListDao {

    @Update
    void updatePlayList(PlayListDBS playListDBS);

    @Insert
    void insertPlayList(PlayListDBS playListDBS);

    @Delete
    void deletePlayList( PlayListDBS playListDBS);


    @Query("SELECT * FROM playlistdbs WHERE musicianId =:musicianId")
    LiveData<List<PlayListDBS>> getAllPlayList( int musicianId);

    // האם פלייליסט קיים על פי שם
    @Query("SELECT EXISTS(SELECT 1 FROM PlayListDBS WHERE playListName=:playListName AND musicianId=:musicianId)")
    boolean isPlayIstExist(String playListName, int musicianId);

    // קבלת פלייליסט לפי ID
    @Query( "SELECT *FROM PlayListDBS WHERE playListId=:playListId")
    PlayListDBS getPlayListById(int playListId);

    //של מוזיקאי קבלת פלייליסט על פי שם ו  id
    // קבלת פלייליסטים על פי שם ו-ID של מוזיקאי
    @Query("SELECT * FROM PlayListDBS WHERE playListName LIKE :query AND musicianId = :musicianId")
    LiveData<List<PlayListDBS>> getAllPlayListByNameAndId(String query, int musicianId);



}
