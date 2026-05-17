package com.example.finalproject.DBC;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PlayListAndSongDAO {


    @Update
    void updatePlayListAndSong(PlayListAndSongDBS playListAndSongDBS);


    // אם הצימוד כבר קיים מתעלם וךלא מוסיף
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    void insertPlayListAndSong(PlayListAndSongDBS playListAndSongDBS);

    @Delete
    void deletePlayListAndSong( PlayListAndSongDBS playListAndSongDBS);


    @Query("SELECT * FROM PlayListAndSongDBS")
    LiveData<List<PlayListAndSongDBS>> getAllPlayList();

    // האם שיר קיים על פי id
    @Query("SELECT EXISTS(SELECT 1 FROM PlayListAndSongDBS WHERE songId = :songId)")
    boolean isSongExistsById(int songId);
    @Query("DELETE FROM PlayListAndSongDBS WHERE playListId = :playlistId")
    void deleteByPlaylistId(int playlistId);



    // בדיקה האם שיר קיים לפלייליסט מסויי
    @Query("SELECT EXISTS(SELECT 1 FROM PlayListAndSongDBS WHERE playlistId=:playlistId AND songId=:songId )")
    boolean isSongExists(int playlistId,int songId);

    // מחיקת שיר מתוך פלייליסט
    @Query("DELETE FROM PlayListAndSongDBS WHERE playListId = :playlistId AND songId = :songId")
    void deleteSongFromPlaylist(int playlistId, int songId);

    // האם אקסא קיים על פי id
    @Query("SELECT EXISTS(SELECT 1 FROM PlayListAndSongDBS WHERE musicianId = :musicianId AND textId=:textId  )")
    boolean isTextExsists(int musicianId , int textId);




}
