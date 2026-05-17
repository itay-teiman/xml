package com.example.finalproject.DBC;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class PlaceDBS {

    @PrimaryKey (autoGenerate = true)
    public int palceId;
 public String namePlace;
 public  int musicianId;
 public int numberOfPeople;
 public    int price;
 public  double income;
 public  int ticketPrice;
}
