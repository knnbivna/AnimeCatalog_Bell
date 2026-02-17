package com.example.animecatalog.db;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "watched_anime")
public class WatchedAnime {
    @PrimaryKey
    public int animeId;
    public String title;
    public String imageUrl;

    public WatchedAnime(int animeId, String title, String imageUrl) {
        this.animeId = animeId;
        this.title = title;
        this.imageUrl = imageUrl;
    }
}