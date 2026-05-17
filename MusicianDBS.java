package com.example.finalproject.DBC;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Entity;
import androidx.room.Insert;
import androidx.room.PrimaryKey;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Entity
public class MusicianDBS {


    @PrimaryKey(autoGenerate = true)
    public int id;

    public String name;


    public  String password;


    @Dao
    public static interface MusicianDao {

        @Insert
        void insertMusician(MusicianDBS musicianDBS);

        @Delete
        void deleteMusician (MusicianDBS musicianDBS);

        @Update
        void  updateMusician(MusicianDBS musicianDBS);

         @Query("SELECT * FROM MusicianDBS")
         LiveData<List<MusicianDBS>> getAllMusician();

         // האם משתמש קיים על פי שם
        @Query("SELECT EXISTS(SELECT 1 From MusicianDBS WHERE name =:name )")
        boolean isMusicianDBSExists(String name);



        @Query( "SELECT *FROM MusicianDBS WHERE name =:name LIMIT 1")
        MusicianDBS  getMusicianByName( String name);

        @Query("SELECT * FROM MusicianDBS WHERE id = :id")
        LiveData<MusicianDBS> getMusicianById(int id);


        // פונקציה שמחזירה מוזקאי לפי תעודת זהות ומגבילה לאחד
        @Query("SELECT * FROM MusicianDBS WHERE id = :id LIMIT 1")
        MusicianDBS getMusicianByIdSync(int id);








    }
}
