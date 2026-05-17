package com.example.finalproject.DBC;


import androidx.room.Entity;

@Entity (primaryKeys = {"playListId","songId"})
public class PlayListAndSongDBS {

    public  int playListId;
    public  int songId;

    public  int musicianId;

    public  int textId;

}
