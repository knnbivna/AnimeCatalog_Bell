package com.example.animecatalog.model;

import java.util.List;

public class GenreSection {
    private String genreName;
    private List<com.example.animecatalog.model.Anime> animeList;

    public GenreSection(String genreName, List<com.example.animecatalog.model.Anime> animeList) {
        this.genreName = genreName;
        this.animeList = animeList;
    }

    public String getGenreName() {
        return genreName;
    }

    public List<com.example.animecatalog.model.Anime> getAnimeList() {
        return animeList;
    }
}