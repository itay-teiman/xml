package com.example.finalproject.DBC;


import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.util.List;

@Entity
public class PlayListDBS {


    @PrimaryKey (autoGenerate = true)
    public int playListId;

    public String playListName;

    public  int musicianId;




}
