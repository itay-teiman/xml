package com.example.finalproject.DBC;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class CurrentUserDBS {

    @PrimaryKey(autoGenerate = true)
    public int id;
    public int musicianId;

}
