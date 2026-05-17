package com.example.finalproject.DBC;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class TextDBS {

    @PrimaryKey (autoGenerate = true)
     public int textId;
   public String textTitle;
   public   String text;
   public int musicianId;


}
