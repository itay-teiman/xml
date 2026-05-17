package com.example.finalproject.DBC;

import androidx.annotation.NonNull;
import androidx.room.Entity;

@Entity(primaryKeys = {"playListId","itemType","itemId"})
public class PlayListItem {

    public  int playListId;
    @NonNull
    public String itemType=" ";
    public int itemId;
    public  int itemOrder;

    public int musicianId;


}
