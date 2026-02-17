package com.example.animecatalog.model;

import androidx.room.Entity;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.example.animecatalog.network.Converters;
import java.util.List;

@Entity(tableName = "favorite_anime")
public class FavoriteAnime {
    @PrimaryKey
    private int id;
    private String title;
    private String imageUrl;
    private double rating; // Общий рейтинг
    private float userRating; // ТВОЯ ЛИЧНАЯ ОЦЕНКА

    @TypeConverters(Converters.class)
    private List<String> genres;

    public FavoriteAnime(int id, String title, String imageUrl, double rating, List<String> genres, float userRating) {
        this.id = id;
        this.title = title;
        this.imageUrl = imageUrl;
        this.rating = rating;
        this.genres = genres;
        this.userRating = userRating;
    }

    // Геттеры
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getImageUrl() { return imageUrl; }
    public double getRating() { return rating; }
    public List<String> getGenres() { return genres; }
    public float getUserRating() { return userRating; }

    // Сеттер для обновления оценки
    public void setUserRating(float userRating) { this.userRating = userRating; }
}