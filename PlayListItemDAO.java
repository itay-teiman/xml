package com.example.finalproject.DBC;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PlayListItemDAO {

    @Delete
    public void deletePlayListItem(PlayListItem playListItem);

    @Insert
    public  void insertPlayListItem(PlayListItem playListItem);

    @Update
     public  void updatePlayListItem(PlayListItem playListItem);

    @Query("SELECT* FROM playlistitem WHERE musicianId=:musicianId")
    LiveData<List<PlayListItem>> getAllPlayListItem(int musicianId);


    @Query("SELECT * FROM (SELECT 1 FROM playlistitem WHERE itemType=:itemtype AND  itemId=:itemId AND musicianId=:musicianId AND playListId=:playListId)")
    public boolean isItemExists(String itemtype, int itemId, int musicianId , int playListId);



    // שליפת כל הנתונים על פי הסדר שנקבע בitemOrder
    @Query("SELECT * FROM PlayListItem WHERE playListId = :playlistId AND musicianId = :musicianId ORDER BY itemOrder ASC")
    LiveData<List<PlayListItem>> getItemsByPlaylist(int playlistId, int musicianId);

    // קבלת שיר פריט לפי id
    @Query("SELECT * FROM  PlayListItem WHERE itemId=:itemid")
    PlayListItem getItemById(int itemid);


    @Query("SELECT EXISTS (SELECT 1 FROM playlistitem WHERE itemId =:itemId AND musicianId=:musicianId)")
    boolean isSongExist(int itemId,int musicianId);
}
