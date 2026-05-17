package com.example.finalproject.DBC;


import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface CurrentUserDao {


    @Update
    public void updateCurrentUser(CurrentUserDBS currentUserDBS);

    @Insert
    public void insertCurrentUser(CurrentUserDBS currentUserDBS);

    @Delete
    public void deleteCurrentUser(CurrentUserDBS currentUserDBS);


    @Query("SELECT * FROM CurrentUserDBS")
    LiveData<List<CurrentUserDBS>> getAllCurrentUser();

    @Query("DELETE FROM CurrentUserDBS")
    void deleteAll();

    @Query("SELECT * FROM CurrentUserDBS")
    List<CurrentUserDBS> getAllCurrentUserSync();

}
