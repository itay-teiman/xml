package com.example.finalproject.DBC;


import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {MusicianDBS.class ,ShowDBS.class, PlaceDBS.class,SongDBS.class,PlayListDBS.class,PlayListAndSongDBS.class, TextDBS.class,PlayListItem.class,CurrentUserDBS.class},version = 5)
public abstract class AppDBS extends RoomDatabase {
    private  static volatile AppDBS INSTANCE;


    public abstract MusicianDBS.MusicianDao musicianDao();
    public  abstract ShowDao showDao();
   public  abstract  PlaceDao placeDao();
   public  abstract  SongDao songDao();
   public abstract  PlayListDao playListDao();
   public  abstract  PlayListAndSongDAO playListAndSongDAO();
   public  abstract  TextDao textDao();
   public  abstract PlayListItemDAO playListItemDAO();
   public  abstract CurrentUserDao currentUserDao();





    public static AppDBS getDatabase(final Context context){
        if(INSTANCE == null){
            synchronized ((AppDBS.class)){
                if(INSTANCE==null){
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),AppDBS.class,"myDB").fallbackToDestructiveMigration()
                            .build();



                }

            }
        }

        return INSTANCE;
    }



}
