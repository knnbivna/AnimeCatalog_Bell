package com.example.animecatalog;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.example.animecatalog.model.FavoriteAnime;
import com.example.animecatalog.db.WatchedAnime;
import com.example.animecatalog.db.WatchedAnimeDao;

// --- ОБНОВЛЕНО: version = 2 (или любое число больше старого) ---
@Database(entities = {FavoriteAnime.class, WatchedAnime.class}, version = 2)
public abstract class AppDatabase extends RoomDatabase {
    public abstract AnimeDao animeDao();
    public abstract WatchedAnimeDao watchedAnimeDao();
}