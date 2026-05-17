package com.example.finalproject.DBC;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;


@Dao
public interface ShowDao {

    @Insert
    public  void insertShow(ShowDBS showDBS);


    @Delete
    public void deleteShow(ShowDBS showDBS);


    @Update
    public void update(ShowDBS showDBS);


    @Query("SELECT * FROM ShowDBS WHERE musicianId=:Mid  ")
    public LiveData<List<ShowDBS>> getAllShow( int Mid);

    // קבלת הופעה על  id
    @Query("SELECT * FROM showdbs WHERE showId= :showId")
    public  abstract  ShowDBS getShowById (int showId);

    @Query("SELECT * FROM ShowDBS WHERE showName LIKE :Sname || '%' AND  musicianId =:Mid")
    public abstract  LiveData<List<ShowDBS>>  getAllShowsbyIdAndName (String Sname, int Mid );

    @Query("SELECT * FROM ShowDBS  WHERE time =:time AND musicianId=:Mid")
    public  abstract  LiveData<List<ShowDBS>> getAllShowsbyIdAndTime (int time,int Mid);

    @Query("SELECT * FROM  ShowDBS WHERE date BETWEEN :dateStart AND :dateEnd AND musicianId=:Mid  ")
    public abstract LiveData<List<ShowDBS>> getAllShowsbyDateRangeAndId(Long dateStart, Long dateEnd, int Mid);

    // בדיקה האם יש שימוש במקום מסויים
    @Query("SELECT EXISTS(SELECT * FROM ShowDBS WHERE placeId= :placeId)")
    boolean isPlaceInUse(int placeId);


    // פעולה שמחזירה את ה id ה max כלומר האחרון
    @Query("SELECT MAX(showId) FROM  showdbs WHERE musicianId=:musicianId")
    int getResentId(int musicianId);
    @Query("SELECT EXISTS(SELECT * FROM ShowDBS WHERE playListId=:playListId)")
    boolean isPlayListExist(int playListId);



}
