package com.example.animecatalog;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.OnConflictStrategy;
import androidx.room.Query;

import com.example.animecatalog.model.FavoriteAnime;

import java.util.List;

@Dao
public interface AnimeDao {

    // Получить все избранное
    @Query("SELECT * FROM favorite_anime")
    LiveData<List<FavoriteAnime>> getAllFavorites();

    // Вставить или обновить
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(FavoriteAnime anime);

    // Удалить
    @Delete
    void delete(FavoriteAnime anime);

    // Получить по ID (для проверки)
    @Query("SELECT * FROM favorite_anime WHERE id = :id LIMIT 1")
    FavoriteAnime getFavoriteById(int id);
}