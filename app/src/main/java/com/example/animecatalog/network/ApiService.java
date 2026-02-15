package com.example.animecatalog.network;

import com.example.animecatalog.model.Anime;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    // Получаем список всех аниме
    @GET("anime") // Путь к нашему Mock-запросу
    Call<List<Anime>> getAnimeList();
}