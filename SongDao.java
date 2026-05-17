package com.example.finalproject.DBC;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import java.util.List;

@Dao
public interface SongDao {

    @Update
    void updateSong(SongDBS songDBS);

    @Insert
    void InsertSong (SongDBS songDBS);

    @Delete
    void DeleteSong(SongDBS songDBS);

    @Query("SELECT * FROM SongDBS WHERE musicianId = :musicianId")
    LiveData<List<SongDBS>> getAllSongs (int musicianId);

    // האם שיר קיים על פי שם
    @Query("SELECT EXISTS(SELECT 1 FROM SongDBS WHERE songName = :songName AND musicianId = :musicianId)")
    boolean isSongExistsByName(String songName, int musicianId);


    @Query("SELECT * FROM SongDBS WHERE songId = :songId")
    SongDBS getSongById(int songId);

    @Query("SELECT * FROM SongDBS WHERE songId = :songId AND musicianId = :musicianId")
    SongDBS getSongByIdAndMusicianId(int songId, int musicianId);

    // קבלת שיר על ידי שם
    @Query("SELECT * FROM SongDBS WHERE songName LIKE :songName AND musicianId = :musicianId")
    LiveData<List<SongDBS>> getAllSongByName(String songName, int musicianId);
}