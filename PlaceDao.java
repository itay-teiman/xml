package com.example.finalproject.DBC;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface PlaceDao {

    @Update
    void updatePlace(PlaceDBS placeDBS);

    @Delete
    void deletePlace(PlaceDBS placeDBS);

    @Insert
    void  insertPlace(PlaceDBS placeDBS);

    @Query("SELECT * FROM PlaceDBS WHERE musicianId=:musicianId")
    LiveData<List<PlaceDBS>> getAllPlaces( int musicianId);

    // קבלת מקום לפי id
    @Query("SELECT * FROM PlaceDBS WHERE palceId= :palceId")
    PlaceDBS getPlaceById (int palceId);

    // קבלת כל המקומות לפי שם וid של אומן
    @Query("SELECT * FROM PlaceDBS WHERE  musicianId=:musicianId AND namePlace LIKE :name ")
    LiveData<List<PlaceDBS> > getAllPlaceByNameAndId(int  musicianId, String name );
}
