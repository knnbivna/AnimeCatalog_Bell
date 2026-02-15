package com.example.animecatalog;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import com.example.animecatalog.model.FavoriteAnime;
// *** ДОБАВЬТЕ ЭТОТ ИМПОРТ ***
import com.example.animecatalog.db.WatchedAnime;
import com.example.animecatalog.db.WatchedAnimeDao;
// ----------------------------

// *** ДОБАВЛЯЕМ WatchedAnime.class В entities ***
@Database(entities = {FavoriteAnime.class, WatchedAnime.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract AnimeDao animeDao();
    // *** ДОБАВЛЯЕМ DAO ДЛЯ ПРОСМОТРЕННЫХ ***
    public abstract WatchedAnimeDao watchedAnimeDao();
}