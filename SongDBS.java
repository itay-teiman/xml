package com.example.finalproject.DBC;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
@Entity

public class SongDBS {

    @PrimaryKey(autoGenerate = true)
    public  int songId;
    public  int musicianId;
    public String songName;
    //  מתשנה לשמירת הקישור למילות השיר
    public String wordsPdfUrl;
    public String CordsPdfUrl;

}
