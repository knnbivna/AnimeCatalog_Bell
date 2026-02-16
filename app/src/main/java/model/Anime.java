package com.example.animecatalog.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable; // 1. Импортируем Serializable
import java.util.List;

// 2. Реализуем интерфейс Serializable
public class Anime implements Serializable {
    @SerializedName("id")
    private int id;

    @SerializedName("title")
    private String title;

    @SerializedName("description")
    private String description;

    @SerializedName("imageUrl")
    private String imageUrl;

    @SerializedName("genres")
    private List<String> genres;

    @SerializedName("episodes")
    private int episodes;

    @SerializedName("score")
    private double score;

    @SerializedName("status")
    private String status;

    @SerializedName("year")
    private int year;

    @SerializedName("type")
    private String type;

    @SerializedName("studio")
    private String studio;

    @SerializedName("rating")
    private String rating;

    public Anime(int id, String title, String description, String imageUrl, List<String> genres, int episodes, double score, String status, int year, String type, String studio, String rating) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.imageUrl = imageUrl;
        this.genres = genres;
        this.episodes = episodes;
        this.score = score;
        this.status = status;
        this.year = year;
        this.type = type;
        this.studio = studio;
        this.rating = rating;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getImageUrl() { return imageUrl; }
    public List<String> getGenres() { return genres; }
    public int getEpisodes() { return episodes; }
    public double getScore() { return score; }
    public String getStatus() { return status; }
    public int getYear() { return year; }
    public String getType() { return type; }
    public String getStudio() { return studio; }
    public String getRating() { return rating; }
}