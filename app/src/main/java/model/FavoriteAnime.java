package com.example.animecatalog.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.example.animecatalog.network.Converters; // --- СОЗДАДИМ ЭТОТ КЛАСС ---
import java.util.List;

@Entity(tableName = "favorite_anime")
public class FavoriteAnime {
    @PrimaryKey
    private int id;
    private String title;
    private String imageUrl;
    private double rating;

    @TypeConverters(Converters.class) // --- ИСПОЛЬЗУЕМ КОНВЕРТЕР ---
    private List<String> genres;

    public FavoriteAnime(int id, String title, String imageUrl, double rating, List<String> genres) {
        this.id = id;
        this.title = title;
        this.imageUrl = imageUrl;
        this.rating = rating;
        this.genres = genres;
    }

    // Геттеры
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getImageUrl() { return imageUrl; }
    public double getRating() { return rating; }
    public List<String> getGenres() { return genres; }
}