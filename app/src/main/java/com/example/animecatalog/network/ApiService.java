package com.example.animecatalog.network;

import com.example.animecatalog.model.Anime;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {
    @GET("anime")
    Call<List<Anime>> getAnimeList();
}