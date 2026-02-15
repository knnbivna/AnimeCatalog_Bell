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

    // Получить список всех избранных для отображения в FavoritesFragment
    @Query("SELECT * FROM favorite_anime")
    LiveData<List<FavoriteAnime>> getAllFavorites();

    // Вставить аниме (если такое id уже есть, заменить новым)
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    void insert(FavoriteAnime anime);

    // Удалить аниме
    @Delete
    void delete(FavoriteAnime anime);

    // --- МЕТОД ДЛЯ ПРОВЕРКИ СОСТОЯНИЯ ЗВЕЗДОЧКИ ---
    // Проверить, есть ли аниме с таким ID в базе избранного
    @Query("SELECT * FROM favorite_anime WHERE id = :id LIMIT 1")
    FavoriteAnime getFavoriteById(int id);
}