package com.example.animecatalog.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

public class Anime implements Serializable {
    @SerializedName("id")
    private int id;

    @SerializedName("title")
    private String title;

    @SerializedName("description")
    private String description;

    @SerializedName("imageUrl")
    private String imageUrl;

    // --- ИСПРАВЛЕНО: Было "rating" ---
    @SerializedName("score")
    private double rating;

    @SerializedName("genres")
    private List<String> genres;

    // --- ИСПРАВЛЕНО: Было "episodesCount" ---
    @SerializedName("episodes")
    private int episodesCount;

    @SerializedName("type")
    private String type;

    @SerializedName("status")
    private String status;

    // Конструктор, геттеры... (оставьте без изменений)
    public Anime(int id, String title, String description, String imageUrl, double rating,
                 List<String> genres, int episodesCount, String type, String status) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.rating = rating;
        this.genres = genres;
        this.episodesCount = episodesCount;
        this.type = type;
        this.status = status;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
    public double getRating() { return rating; }
    public List<String> getGenres() { return genres; }
    public int getEpisodesCount() { return episodesCount; }
    public String getType() { return type; }
    public String getStatus() { return status; }
}