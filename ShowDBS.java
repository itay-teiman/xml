package com.example.finalproject.DBC;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class ShowDBS {
    @PrimaryKey(autoGenerate = true)
    public  int showId;
    public  String showName;
    public int time;
    public  int musicianId;
    public  int playListId;
    public  int placeId;
    public long date;
    public int notificationTime;
    public float rating;



}
