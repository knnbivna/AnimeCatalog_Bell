package com.example.animecatalog.db;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

// Таблица будет называться "watched_anime"
@Entity(tableName = "watched_anime")
public class WatchedAnime {
    @PrimaryKey
    public int animeId; // ID аниме из API

    public WatchedAnime(int animeId) {
        this.animeId = animeId;
    }
}